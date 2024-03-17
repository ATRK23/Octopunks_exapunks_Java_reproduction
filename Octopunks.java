import java.util.ArrayList;
import java.util.Scanner;

/**
 * Octopunks est le programme principal du jeu.
 */
public class Octopunks {
    /**
     * Méthode principale du jeu.
     *
     * @param args Les arguments de la ligne de commande.
     */
    public static void main(String[] args) {
        //demander un niveau a l'user ==============
        int niveauChoisi = demanderNiveau();
        //==========================================
        
        //mise en page
        clearConsole();
        System.out.println();
        System.out.println("___________________________________________________________");
        System.out.println("C'est parti pour le niveau "+niveauChoisi+" !!");

        switch(niveauChoisi){
            case 1:
                //Niveau 1 : 1 seul robot qui peut se déplacer dans 3 pièces
                Level lvl1 = new Level(1);

                Piece piece1 = new Piece("Piece 1", 5, PieceType.DEPART);
                Piece piece2 = new Piece("Piece 2", 5, PieceType.NONE);
                Piece piece3 = new Piece("Piece 3", 5, PieceType.ARRIVEE);

                double rand = Math.random();
                if (rand < 0.5) {
                    File File1 = new File(200, new Point(3, 0));
                    int rand2 = (int) (Math.random() * 10);
                    for (int i = 0; i < rand2; i++) {
                        int rand3 = (int) (Math.random() * 100);
                        File1.add(rand3);
                    }
                    piece1.ajouterEntity(File1, File1.getCoord());
                }

                Robot R1 = new Robot("XA", piece1, new Point(2, 2));

                new Porte("P1", 10, piece1, new Point(4, 4), piece2, new Point(0,0));
                new Porte("P2", 20, piece2, new Point(4, 4), piece3, new Point(0,0));

                Stack File2 = new Stack(199, new Point(1, 3));
                File2.add(2);
                File2.add(4);
                File2.add(6);
                piece2.ajouterEntity(File2, File2.getCoord());
        
                lvl1.addPiece(piece1); //tres important que les addPiece soit dans l'ordre
                lvl1.addPiece(piece2);
                lvl1.addPiece(piece3);
                //Fin niveau 1=========================================
                jouer(lvl1);
                break;

            case 2:
                 //Creer Niveau 2 (test asynchrone)===========================================
                Level lvl2 = new Level(2);
                Piece p1 = new Piece("Piece 1", 5, PieceType.DEPART);
                Piece p2 = new Piece("Piece 2", 5, PieceType.NONE);
                Piece p3 = new Piece("Piece 3", 5, PieceType.ARRIVEE);

                new Porte("p1", 150, p1, new Point(4, 4), p2, new Point(0, 0));
                new Porte("p2", 250, p2, new Point(4, 4), p3, new Point(0, 0));

                Robot R2 = new Robot("XA", p1, new Point(0, 0));
                Robot R3 = new Robot("XB", p1, new Point(1, 0));

                File f1 = new File(200, new Point(3, 0));
                f1.add(2);
                f1.add(4);
                f1.add(6);

                File f2 = new File(199, new Point(3, 1));
                f2.add(5);
                f2.add(7);
                f2.add(9);

                p1.ajouterEntity(f1, f1.getCoord());
                p2.ajouterEntity(f2, f2.getCoord());

                lvl2.addPiece(p1);
                lvl2.addPiece(p2);
                lvl2.addPiece(p3);
                //FIN niveau 2 ======================================
                jouer(lvl2);
                break;

            case 3:

                Level lvl3 = new Level(3);

                Piece P1 = new Piece("Piece 1", 5, PieceType.DEPART);
                Piece P2 = new Piece("Piece 2", 5, PieceType.NONE);
                Piece P3 = new Piece("Piece 3", 5, PieceType.NONE);
                Piece P4 = new Piece("Piece 4", 5, PieceType.ARRIVEE);

                new Porte("p1", 150, P1, new Point(4, 4), P2, new Point(0, 0));
                new Porte("p2", 250, P2, new Point(4, 4), P3, new Point(0, 0));
                new Porte("p3", 250, P3, new Point(4, 4), P4, new Point(0, 0));

                
                Stack F2 = new Stack(200, new Point(1, 3));
                F2.add(2);
                F2.add(4);
                F2.add(6);
                
                Queue F3 = new Queue(199, new Point(1, 4));
                F3.add(5);
                F3.add(7);
                F3.add(9);
                P1.ajouterEntity(F3, F3.getCoord());
                
                Robot R4 = new Robot("XA", P1, new Point(0, 0), F2);
                
                lvl3.addPiece(P1);
                lvl3.addPiece(P2);
                lvl3.addPiece(P3);
                lvl3.addPiece(P4);
                
                jouer(lvl3);
                break;

            default:
                throw new IllegalArgumentException("Niveau inexistant ou invalide");
        }
    }
    //fin main ========================================================================================================================




    /**
     * Joue un niveau.
     *
     * @param niveau Le niveau à jouer.
     */
    public static void jouer(Level niveau){
        niveau.afficherLevel();
        System.out.println("Entrez HELP pour obtenir de l'aide sur les commandes");
        for(Robot r : niveau.getAllRobotsInLevel()){ //pour chaque robot on demande sa liste d'instruction (un robot a la fois)
            ArrayList<Instruction> instructions = new ArrayList<>(AssembleurParser.demanderInstructions(r));
            for(Instruction i : instructions){
                r.addInstruction(i);
            }
        }
        demanderPas(niveau);
    }

    /**
     * Demande à l'utilisateur de choisir un niveau.
     *
     * @return Le niveau choisi par l'utilisateur.
     */
    public static int demanderNiveau() {
        Scanner scanner = new Scanner(System.in); // si il y a un warning ici c'est normal
        System.out.println();
        int niveauChoisi = -1;
        while (true) {
            System.out.print("Choisir un niveau : 1, 2 ou 3");
            System.out.println();
            if (scanner.hasNextInt()) {
                niveauChoisi = scanner.nextInt();
                if (niveauChoisi >= 1 && niveauChoisi <= 3) {  
                    //scanner.close();   //a changer en fonction du nombre de niveau
                    return niveauChoisi;
                } else {
                    System.out.println("Le niveau choisi doit être entre 1 et 3");
                }
            } else {
                System.out.println("Veuillez entrer un nombre valide");
                scanner.next();
            }
            scanner.nextLine(); 
        }
    } 
    /*je ne ferme pas ce scanner car je ne peux pas réouvrir l'entrée standard System.in après,
         ce dont j'ai besoin de faire pour les instructions à parser. 
            (d'après ce que j'ai compris)
                Pas de mémory leak car les deux fonction ci-dessus et ci-dessous s'executent direcement l'une après l'autre (la deuxieme ferme le scanner)*/


    /**
     * Demande à l'utilisateur de passer au pas d'instruction suivant ou d'exécuter tous les pas d'instruction.
     *
     * @param niveau Le niveau à jouer.
     */
    public static void demanderPas(Level niveau){
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println();
            System.out.println("Appuyez sur Entrée pour passer au pas d'instruction suivant, Entrez RUN pour executez tous les pas d'instruction");
            System.out.print("");
            if(scanner.hasNextLine()){
                String inputLine = scanner.nextLine();
                if (inputLine.equals("RUN")) {
                    niveau.runAsynchrone();
                    clearConsole();
                    clearConsole();
                    System.out.println();
                    niveau.afficherLevel();
                    break; // Sort de la boucle si l'utilisateur entre END
                }
                niveau.pasAsynchrone();

                int cpt=0;
                for(Robot r : niveau.getAllRobotsInLevel()){
                    if(!(r.aFini())){
                        cpt++; //on incrémente s'il y a un robot qui n'a pas fini
                    }
                }
                if(cpt == 0){ //si tous les robot on fini on arrête;
                    clearConsole();
                    clearConsole();
                    niveau.afficherLevel();
                    break;
                }
            }
            clearConsole();
            clearConsole();
            niveau.afficherLevel();
            //System.out.println();
            //System.out.println("Appuyez sur Entrée pour passer au pas d'instruction suivant, Entrez RUN pour executez tous les pas d'instruction");
        }
        scanner.close();
    }

    
    /**
     * Mise en page, clear la console
     */
    public static void clearConsole() { // nettoyer la console pour que ce soit propre et que ca donne un semblant d'animation
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
