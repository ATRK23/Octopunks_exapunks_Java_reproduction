import java.util.ArrayList;
import java.util.Scanner;

public class AssembleurParser {
    private static Robot currentRobot;

    public static Instruction parseLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            //throw new IllegalArgumentException("Ligne d'entrée vide.");
            return null;
        }
    
        String[] parts = line.trim().split("\\s+");
    
        if (parts.length < 1) {
            return null;
            //throw new IllegalArgumentException("Opérateur manquant.");
        }
    
        String name = parts[0];
        if (!isValidOperator(name)) {
            return new Instruction("InvalidName", null);
            //throw new IllegalArgumentException("Opérateur invalide : " + name);
        }
    
        ArrayList<String> arguments = new ArrayList<>();
        for (int i = 1; i < parts.length; i++) {
            arguments.add(parts[i]);
        }

        switch(name){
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
            case "COPY":
                if(arguments.size() != 2){
                    return new Instruction("InvalidArgs", null);
                }
                break;
            case "SEEK":
                if(arguments.size() != 1){
                    return new Instruction("InvalidArgs", null);
                }
                break;
            case "GRAB":
                if(arguments.size() != 1){
                    return new Instruction("InvalidArgs", null);
                }
            case "DROP":
                if(arguments.size() != 1){
                    return new Instruction("InvalidArgs", null);
                }
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
                if(arguments.size() != 3){
                    return new Instruction("InvalidArgs", null);
                }
                break;

            default:
                break;
            
        }
    
        return new Instruction(name, arguments, currentRobot);
    }

    private static boolean isValidOperator(String operator) {
        return operator.equals("ADDI") || operator.equals("SUBI") || operator.equals("MULI") ||
               operator.equals("DIVI") || operator.equals("MODI") || operator.equals("COPY") ||
               operator.equals("LINK") || operator.equals("DROP") || operator.equals("GRAB") || operator.equals("KILL") || operator.equals("MAKE") || 
               operator.equals("SEEK") || operator.equals("MAKELIFO") || operator.equals("MAKEFIFO") || operator.equals("TEOF");
    }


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