public class Fichier extends Entity {

    private int id;
    private Piece piece;
    private Point coord;

    public Fichier(int id) {
        this.id = id;
    }

    public Fichier(int id, Piece piece, Point coord) {
        this.id = id;
        this.piece = piece;
        this.coord = coord;
    }

    public int getId() {
        return id;
    }

    public Piece getPiece() {
        return piece;
    }

    public Point getCoord() {
        return coord;
    }

    public char getRepresentation() {
        return 'F';
    }

}