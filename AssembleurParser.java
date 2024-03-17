import java.util.ArrayList;
import java.util.Scanner;

/**
 * AssembleurParser est une classe qui permet de parser des instructions à partir d'une chaîne de caractères entrée
 * par l'utilisateur.
 */
public class AssembleurParser {

    private static Robot currentRobot;

    /**
     * Parse une ligne de texte pour en extraire une instruction.
     * 
     * @param line La ligne de texte à parser.
     * @return L'instruction correspondante.
     * 
     * @throws IllegalArgumentException Si la ligne est vide ou si l'opérateur est invalide.
     */
    public static Instruction parseLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
    
        String[] parts = line.trim().split("\\s+");
    
        if (parts.length < 1) {
            return null;
        }
    
        String name = parts[0];
        if (!isValidOperator(name)) {
            return new Instruction("InvalidName", null);
        }
    
        ArrayList<String> arguments = new ArrayList<>();
        for (int i = 1; i < parts.length; i++) {
            arguments.add(parts[i]);
        }

        switch(name){
            case "MAKE":
            case "MAKELIFO":
            case "MAKEFIFO":
            case "TESTEOF":
            case "VOIDF":
            case "WIPE":
                if (arguments.size() != 0) {
                    return new Instruction("InvalidArgs", null);
                }
                break;
            case "LINK":
                if(arguments.size() == 1){
                    int i;
                    try {
                        i = Integer.parseInt(arguments.get(0));
                    } catch (NumberFormatException e){
                        return new Instruction("InvalidArgs", null);
                    }
                } else {
                    return new Instruction("InvalidArgs", null);
                }
                break;
            case "SEEK":
            case "GRAB":
                if(arguments.size() != 1){
                    return new Instruction("InvalidArgs", null);
                }
                    break;
            case "COPY":
                if(arguments.size() != 2){
                    return new Instruction("InvalidArgs", null);
                }
                break;
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
                if(arguments.size() != 3){
                    return new Instruction("InvalidArgs", null);
                }
                break;
            case "HELP":
                System.out.println("Aide d'utilisation des commandes et de certaines fonctionnalités :\n" +
                        "ADDI, SUBI, MULI, DIVI, MODI : opérations arithmétiques | Ordre Arguments : Nombre/Registre Nombre/Registre RegistreDestination\n"
                        + "COPY : copie la valeur d'un registre dans un autre | Ordre Arguments : RegistreSource RegistreDestination\n"+
                        "LINK : crée un lien entre deux robots | Ordre Arguments : IDRobot\n"+
                        "SEEK : Modifie la donnée pointée dans le fichier | Ordre Arguments : IDFile\n"+
                        "TESTEOF : Teste si la fin du fichier est atteinte | Ordre Arguments : Aucun\n"+
                        "VOIDF : Supprime la valeur pointée dans le fichier | Ordre Arguments : Aucun\n"+
                        "GRAB : Attrape le fichier | Ordre Arguments : Aucun\n"+"DROP : Dépose le fichier | Ordre Arguments : Aucun\n"+
                        "KILL : Tue le robot | Ordre Arguments : Aucun\n"+
                        "MAKE : Crée un fichier normal | Ordre Arguments : Aucun\n"+
                        "MAKELIFO : Crée un fichier LIFO | Ordre Arguments : Aucun\n"+
                        "MAKEFIFO : Crée un fichier FIFO | Ordre Arguments : Aucun\n"+
                        "WIPE : Supprime le fichier tenu par le robot | Ordre Arguments : Aucun\n"+
                        "HELP : Affiche l'aide | Ordre Arguments : Aucun\n" +
                        "END : Termine la saisie des commandes | Ordre Arguments : Aucun\n\n"+
                        "Après la saisie des commandes, appuyez sur Entrée pour passer au pas d'instruction suivant, ou entrez RUN et appuyez sur entrée pour exécuter tous les pas d'instruction (de façon asynchrone)\n");
            default:
                break;   
        }
        return new Instruction(name, arguments, currentRobot);
    }

    /**
     * Vérifie si l'opérateur correspond à une instruction qu'on peut donner à un robot.
     * 
     * @param operator L'opérateur à vérifier.
     * @return true si l'opérateur est valide, false sinon.
     */
    private static boolean isValidOperator(String operator) {
        switch (operator) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
            case "COPY":
            case "LINK":
            case "SEEK":
            case "TESTEOF":
            case "VOIDF":
            case "GRAB":
            case "KILL":
            case "MAKE":
            case "MAKELIFO":
            case "MAKEFIFO":
            case "WIPE":
            case "HELP":
                return true;
            default:
                return false;
        }
    }

    /**
     * Demande à l'utilisateur de saisir des instructions pour un robot.
     * 
     * @param robot Le robot pour lequel on demande des instructions.
     * @return La liste des instructions saisies.
     */
    public static ArrayList<Instruction> demanderInstructions(Robot robot) {
        currentRobot = robot;
        Scanner scanner = new Scanner(System.in);
        ArrayList<Instruction> instructions = new ArrayList<>();

        System.out.println("Tapez les commandes à exécuter (Une par ligne, appuyez sur Entrée entre chaque instruction). Tapez END (en majuscules) pour terminer :");

        while (true) {
            System.out.print("Attente de la prochaine instruction pour "+robot.getName()+" : ");
            if(scanner.hasNextLine()){
                String inputLine = scanner.nextLine();
                if (inputLine.equals("END")) {
                    break; // Sort de la boucle si l'utilisateur entre END
                }
                Instruction i = AssembleurParser.parseLine(inputLine);
                switch(i.getName()){
                    case "InvalidName":
                        System.err.println("Instruction non reconnue, elle ne sera pas prise en compte");
                        break;
                    case "InvalidArgs":
                        System.err.println("Pas la bonne syntaxe pour cette instruction, elle ne sera pas prise en compte");
                        break;
                    default:
                        instructions.add(i);
                }
                
            } else {
                System.err.println("Le scanner n'a pas de prochaine ligne.");
            }
        }
        //scanner.close();
        return instructions;
    }
}