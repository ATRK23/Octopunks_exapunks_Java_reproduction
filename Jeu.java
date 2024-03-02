public class Jeu {
    Point spawn;
    public static void main(String[] args){
        System.out.print("Salut ca joue");
        System.out.println();

        Level lvl1 = new Level(1);

        Piece piece1 = new Piece("Piece1", 6, PieceType.DEPART);
        Piece piece2 = new Piece("Piece2", 6, PieceType.NONE);
        Piece piece3 = new Piece("Piece2", 6, PieceType.NONE);
        Piece piece4 = new Piece("Piece3", 6, PieceType.ARRIVEE);

        File fichier1 = new File(24);
        Robot robot1 = new Robot(new Point(2, 3), null);
        
        Porte A1 = new Porte("A1", 100, new Point(3, 5));
        Porte A2 = new Porte("A2", 200, new Point(0, 3), A1);

        Porte A3 = new Porte("A3", 300, new Point(3, 5));
        Porte A4 = new Porte("A4", 400, new Point(0, 3), A3);

        Porte A5 = new Porte("A5", 500, new Point(3, 5));
        Porte A6 = new Porte("A6", 600, new Point(0, 3), A5);

        piece1.ajouterEntity(robot1, new Point(2, 3));
        piece2.ajouterEntity(fichier1, new Point(1, 3));

        piece1.ajouterEntity(A1, new Point(3, 5));
        piece2.ajouterEntity(A2, new Point(0, 3));
        piece2.ajouterEntity(A3, new Point(4, 2));
        piece3.ajouterEntity(A4, new Point(0, 3));
        piece3.ajouterEntity(A5, new Point(4, 2));
        piece4.ajouterEntity(A6, new Point(0, 3));
        

        lvl1.addPiece(piece1);
        lvl1.addPiece(piece2);
        lvl1.addPiece(piece3);
        lvl1.addPiece(piece4);

        lvl1.afficherLevel();

    }
}
