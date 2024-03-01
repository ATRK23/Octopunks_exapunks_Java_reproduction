public class Jeu {
    Point spawn;
    public static void main(String[] args){
        System.out.print("Salut ca joue");
        System.out.println();

        Level lvl1 = new Level(1);

        Piece piece1 = new Piece("Piece1", 6, PieceType.DEPART);
        Piece piece2 = new Piece("Piece2", 6, PieceType.ARRIVEE);

        Robot robot1 = new Robot(new Point(2, 3), null);
        piece1.ajouterEntity(robot1, new Point(2, 3));

        lvl1.addPiece(piece1);
        lvl1.addPiece(piece2);

        lvl1.afficherLevel();

    }
}
