import java.util.ArrayList;

public class Queue extends Fichier {

    private ArrayList<Object> queue;

    public Queue(int id) {
        super(id);
        this.queue = new ArrayList<>();
    }

    public Queue(int id, Piece piece, Point coord) {
        super(id, piece, coord);
        this.queue = new ArrayList<>();
    }

    public void enqueue(Object value) {
        this.queue.add(value);
    }

    public Object dequeue() {
        if (!this.queue.isEmpty()) {
            return this.queue.remove(0);
        }
        return null;
    }

    public Object peek() {
        if (!this.queue.isEmpty()) {
            return this.queue.get(0);
        }
        return null;
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

}