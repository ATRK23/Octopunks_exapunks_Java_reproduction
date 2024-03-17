import java.util.ArrayList;

public class Stack extends File {

    private int pointeur; 
    private ArrayList<Object> stack;

    public Stack(int id) {
        super(id);
        this.pointeur = -1;
        this.stack = new ArrayList<>();
    }

    public Stack(int id, Point coord) {
        super(id, coord);
        this.pointeur = -1;
        this.stack = new ArrayList<>();
    }

    @Override
    public void add(Object value) {
        stack.add(value);
        pointeur++;
    }

    @Override
    public Object remove() {
        if (!isEmpty()) {
            pointeur--;
            return stack.remove(stack.size() - 1);
        }
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public Object getValue() {
        if (isEmpty()) {
            throw new IllegalStateException("La pile est vide");
        }
        Object value = stack.get(pointeur);
        stack.remove(pointeur);
        pointeur--;
        return value;
    }

    @Override
    public void afficherFile() {
        System.out.println("Contenu de la pile " + getId() + " : ");
        if(isEmpty()){
            System.out.println("La pile est vide");
        } else {
            System.out.println("Sommet de la pile : " + stack.get(pointeur)); 
            for (int i = stack.size() - 1; i >= 0; i--) {
                System.out.println(stack.get(i));
            }
        }
    }

    @Override
    public String getType(){
        return "Pile";
    }

    @Override
    public char getRepresentation() {
        return 'S';
    }
}