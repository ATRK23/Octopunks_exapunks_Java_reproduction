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

    public void push(Object value) {
        stack.add(value);
        pointeur++;
    }

    public Object pop() {
        if (!isEmpty()) {
            pointeur--;
            return stack.remove(this.stack.size() - 1);
        }
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public Object getValue() {
        return stack.get(pointeur);
    }

    @Override
    public void afficherFile() {
        System.out.println("Contenu de la pile " + getId() + " : ");
        if(isEmpty()){
            System.out.println("La pile est vide");
        } for (int i = 0; i < stack.size(); i++) {
            System.out.println(stack.get(i));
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