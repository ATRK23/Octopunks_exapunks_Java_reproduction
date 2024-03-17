import java.util.ArrayList;

/**
 * Une pile est un espace de stockage possédant un identifiant et une liste de valeurs.
 */
public class Stack extends File {

    private int pointeur; 
    private ArrayList<Object> stack;

    /**
     * Constructeur de la classe Stack.
     * Initialise une pile avec un id.
     * @param id L'identifiant de la pile.
     */
    public Stack(int id) {
        super(id);
        this.pointeur = -1;
        this.stack = new ArrayList<>();
    }

    /**
     * Constructeur de la classe Stack.
     * Initialise une pile avec un id et des coordonnées.
     * @param id L'identifiant de la pile.
     * @param coord Les coordonnées de la pile.
     */
    public Stack(int id, Point coord) {
        super(id, coord);
        this.pointeur = -1;
        this.stack = new ArrayList<>();
    }

    @Override
    /**
     * Ajoute une valeur à la pile.
     *
     * @param value La valeur à ajouter.
     */
    public void add(Object value) {
        stack.add(value);
        pointeur++;
    }

    @Override
    /**
     * Renvoie la valeur au sommet de la pile.
     *
     * @return La valeur au sommet de la pile.
     */
    public Object remove() {
        if (!isEmpty()) {
            pointeur--;
            return stack.remove(stack.size() - 1);
        }
        return null;
    }
    

    @Override
    /**
     * Renvoie vrai si la pile est vide, faux sinon.
     *
     * @return Vrai si la pile est vide, faux sinon.
     */
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    /**
     * Renvoie la valeur au sommet de la pile.
     *
     * @return La valeur au sommet de la pile.
     */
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
    /**
     * Modifie la valeur pointée par le pointeur de la pile.
     *
     * @param index La valeur à ajouter au pointeur.
     */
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

    @Override/**
     * Renvoie le type de la file.
     *
     * @return Le type de la file.
     */
    public String getType(){
        return "Pile";
    }

    @Override/**
     * Renvoie le caractère représentant la file.
     *
     * @return Le caractère représentant la file.
     */
    public char getRepresentation() {
        return 'S';
    }
}