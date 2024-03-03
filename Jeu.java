public class Jeu {
    Point spawn;
    public static void main(String[] args){
        System.out.print("Salut ca joue");
        System.out.println();

        Level lvl1 = new Level(1);

        Piece piece1 = new Piece("Piece1", 6, PieceType.DEPART);
        Piece piece2 = new Piece("Piece2", 6, PieceType.NONE);
        Piece piece3 = new Piece("Piece3", 6, PieceType.NONE);
        Piece piece4 = new Piece("Piece4", 6, PieceType.ARRIVEE);

        File fichier1 = new File(24);
        Robot robot1 = new Robot(piece1, new Point(0, 0), null);
        
        Porte P1 = new Porte("P1", 10, piece1, new Point(1, 1), piece2, new Point(2, 2));
        Porte P2 = new Porte("P2", 20, piece2, new Point(3, 3), piece3, new Point(4, 4));
        Porte P3 = new Porte("P3", 30, piece3, new Point(5, 5), piece4, new Point(0, 2));

        piece2.ajouterEntity(fichier1, new Point(1, 3));
        
        lvl1.addPiece(piece1);
        lvl1.addPiece(piece2);
        lvl1.addPiece(piece3);
        lvl1.addPiece(piece4);

        lvl1.afficherLevel();

    }
}
