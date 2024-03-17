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

    public void add(Object value) {
        queue.add(value);
    }

    @Override
    public Object remove() {
        if (!queue.isEmpty()) {
            return queue.remove(pointeur);
        }
        return null;
    }

    @Override
    public Object getValue() {
        if (isEmpty()) {
            throw new IllegalStateException("La file est vide");
        }
        Object value = queue.get(pointeur);
        queue.remove(pointeur);
        return value;    
    }

    @Override
    public void afficherFile() {
        System.out.println("Contenu de la file " + getId() + " : ");
        if (isEmpty()) {
            System.out.println("La file est vide");
        } else {
            System.out.println("Tête de la file : " + queue.get(pointeur));
            System.out.println(queue.toString());
        }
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