import java.util.ArrayList;

public class Pile extends Fichier {

    private int pointeur; 
    private ArrayList<Object> stack;

    public Pile(int id) {
        super(id);
        this.pointeur = 0;
        this.stack = new ArrayList<>();
    }

    public Pile(int id, Piece piece, Point coord) {
        super(id, piece, coord);
        this.pointeur = 0;
        this.stack = new ArrayList<>();
    }

    public void push(Object value) {
        this.stack.add(value);
        pointeur++;
    }

    public Object pop() {
        if (!this.stack.isEmpty()) {
            pointeur--;
            return this.stack.remove(this.stack.size() - 1);
        }
        return null;
    }
    
    public boolean isEmpty() {
        return this.stack.isEmpty();
    }

    public Object getValue() {
        return this.stack.get(pointeur);
    }
}