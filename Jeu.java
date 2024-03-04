public class Jeu {
    //Point spawn;
    public static void main(String[] args){
        System.out.print("Salut ca joue");
        System.out.println();

        Level lvl1 = new Level(1);

        Piece piece1 = new Piece("Piece1", 5, PieceType.DEPART);
        Piece piece2 = new Piece("Piece2", 5, PieceType.NONE);
        Piece piece3 = new Piece("Piece3", 5, PieceType.NONE);
        Piece piece4 = new Piece("Piece4", 5, PieceType.ARRIVEE);

        File fichier1 = new File(1);

        Robot a = new Robot(piece1, new Point(2, 2), null);
        
        //Constructeur porte : (Nom, link, piece 1, coordonnées piece 1, piece 2, coordonnées piece 2)
        new Porte("P1", 10, piece1, new Point(1, 1), piece2, new Point(2, 2));
        new Porte("P2", 20, piece2, new Point(3, 3), piece3, new Point(3, 4));
        new Porte("P3", 30, piece3, new Point(4, 4), piece4, new Point(4, 2));

        piece2.ajouterEntity(fichier1, new Point(1, 3));
        
        lvl1.addPiece(piece1); //tres important que les pieces soit dans l'ordre
        lvl1.addPiece(piece2);
        lvl1.addPiece(piece3);
        lvl1.addPiece(piece4);

        lvl1.afficherLevel();

  
        System.out.println("LINK 10 ====================");
        a.link(10);
        lvl1.afficherLevel();

        System.out.println("LINK 20 ====================");
        a.link(20);
        lvl1.afficherLevel();

        System.out.println("LINK -1 ====================");
        a.link(-1);
        lvl1.afficherLevel();

        System.out.println("LINK -1 bis ====================");
        a.link(-1);
        lvl1.afficherLevel();

    }
}
