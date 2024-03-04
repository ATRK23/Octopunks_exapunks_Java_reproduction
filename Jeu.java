import java.util.ArrayList;
import java.util.Scanner;

public class Jeu {

    boolean victoire;
    public static void main(String[] args){

        //Niveau 1============================================
        Level lvl1 = new Level(1);

        Piece piece1 = new Piece("Piece1", 5, PieceType.DEPART);
        Piece piece2 = new Piece("Piece2", 5, PieceType.NONE);
        Piece piece3 = new Piece("Piece3", 5, PieceType.NONE);
        Piece piece4 = new Piece("Piece4", 5, PieceType.ARRIVEE);

        File fichier1 = new File(1);

        Robot a = new Robot(piece1, new Point(2, 2), null);

        a.getRegister("X").setValue(2); //ne jamais faire ca !! c'est juste pour tester l'affichage

        //Constructeur porte : (Nom, link, piece 1, coordonnées piece 1, piece 2, coordonnées piece 2)
        new Porte("P1", 10, piece1, new Point(1, 1), piece2, new Point(2, 2));
        new Porte("P2", 20, piece2, new Point(3, 3), piece3, new Point(3, 4));
        new Porte("P3", 30, piece3, new Point(4, 4), piece4, new Point(4, 2));

        piece2.ajouterEntity(fichier1, new Point(1, 3));
        
        lvl1.addPiece(piece1); //tres important que les addPiece soit dans l'ordre
        lvl1.addPiece(piece2);
        lvl1.addPiece(piece3);
        lvl1.addPiece(piece4);
        //Fin niveau 1=========================================


        //Niveau 2 ===========================================
        Level lvl2 = new Level(2);
        Piece p1 = new Piece("Piece 1", 5, PieceType.DEPART);
        Piece p2 = new Piece("Piece 2", 5, PieceType.ARRIVEE);
        new Porte("p1", 150, p1, new Point(2, 4), p2, new Point(0, 4));
        Robot b = new Robot(p1, new Point(0, 0), null);
        lvl2.addPiece(p1);
        lvl2.addPiece(p2);
        //FIN niveau 2 ======================================





        //demander un niveau a l'user ==============

        System.out.println();
        Scanner scanner = new Scanner(System.in);
        int niveauChoisi=-1;
        while(true){
            System.out.print("Choisir un niveau : 1 ou 2");
            System.out.println();
            if(scanner.hasNextInt()){
                niveauChoisi=scanner.nextInt();
                if(niveauChoisi >= 1 && niveauChoisi <= 2){     //a changer en fonction du nombre de niveau
                    break; //niveau choisi valide
                } else {
                    System.out.println("Le niveau choisi doit être entre 1 et 2");
                }
            } else {
                System.out.println("Veuillez entrer un nombre valide");
                scanner.next();
            }
            scanner.nextLine();
        }
        scanner.close(); //important

        //==========================================

        //mise en page
        clearConsole();
        System.out.println();
        System.out.println("___________________________________________________________");
        System.out.println("C'est parti pour le niveau "+niveauChoisi+" !!");


        switch(niveauChoisi){ // lancer le niveau choisi ==============================
            case 1:
                jouer(lvl1);
                break;
            case 2:
                jouer(lvl2); 
                break;
            default:
                throw new IllegalArgumentException("Niveau inexistant ou invalide");
        }
        //================================= /!\ ajouter autant de case que de niveau !!!

    }

    //methode pour lancer le niveau | boucle jusqu'a une sortie , pas fini
    public static void jouer(Level niveau){
        niveau.afficherLevel();
    }



    //demander la liste d'instruction + la parser
    public ArrayList<Instruction> demanderInstructions(){
        System.out.println("Tapez les commandes a executer (Une par ligne, appuyez sur entrée entre chaque instruction) \t taper END (en maj) quand vous avez terminé");
        //pas terminé
        
    }



    public static void clearConsole() { // nettoyer la console pour que ce soit propre et que ca donne un semblant d'animation
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
