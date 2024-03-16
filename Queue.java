import java.util.ArrayList;

public class Queue extends File {

    private int pointeur;
    private ArrayList<Object> queue;

    public Queue(int id) {
        super(id);
        this.pointeur = 0;
        this.queue = new ArrayList<>();
    }

    public Queue(int id, Point coord) {
        super(id, coord);
        this.pointeur = 0;
        this.queue = new ArrayList<>();
    }

    public void enqueue(Object value) {
        queue.add(value);
    }

    public Object dequeue() {
        if (!queue.isEmpty()) {
            return queue.remove(pointeur);
        }
        return null;
    }

    public Object peek() {
        if (!queue.isEmpty()) {
            return queue.get(pointeur);
        }
        return null;
    }

    @Override
    public Object getValue() {
        if (isEmpty()) {
            throw new IllegalStateException("La file est vide");
        }
        return queue.get(pointeur);
        
    }

    @Override
    public void afficherFile() {
        System.out.println("Contenu de la file " + getId() + " : ");
        System.out.println(queue.toString());
        // for (int i = 0; i < queue.size(); i++) {
        //     System.out.println(queue.get(i));
        // }
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    @Override
    public String getType(){
        return "File";
    }

    @Override
    public char getRepresentation() {
        return 'Q';
    }
}