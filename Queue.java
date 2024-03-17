import java.util.ArrayList;

/**
 * Une file est un espace de stockage possédant un identifiant et une liste de valeurs.
 */
public class Queue extends File {

    private int pointeur;
    private ArrayList<Object> queue;

    /**
     * Constructeur de la classe Queue.
     * Initialise une file avec un id.
     * @param id L'identifiant de la file.
     */
    public Queue(int id) {
        super(id);
        this.pointeur = 0;
        this.queue = new ArrayList<>();
    }

    /**
     * Constructeur de la classe Queue.
     * Initialise une file avec un id et des coordonnées représenté par un objet de type Point.
     * @param id L'identifiant de la file.
     * @param coord Les coordonnées de la file.
     */
    public Queue(int id, Point coord) {
        super(id, coord);
        this.pointeur = 0;
        this.queue = new ArrayList<>();
    }

    /**
     * Ajoute une valeur à la file.
     *
     * @param value La valeur à ajouter.
     */
    public void add(Object value) {
        queue.add(value);
    }

    /**
     * Supprime la valeur au sommet de la file.
     */
    @Override
    public Object remove() {
        if (!queue.isEmpty()) {
            return queue.remove(pointeur);
        }
        return null;
    }

    /**
     * Renvoie la valeur au sommet de la file.
     *
     * @return La valeur au sommet de la file.
     */
    @Override
    public Object getValue() {
        if (isEmpty()) {
            throw new IllegalStateException("La file est vide");
        }
        Object value = queue.get(pointeur);
        queue.remove(pointeur);
        return value;    
    }

    /**
     * Affiche la file.
     */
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

   /**
     * Renvoie vrai si la file est vide, faux sinon.
     *
     * @return Vrai si la file est vide, faux sinon.
     */
    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }


    @Override
    /**
     *
     *
     * @return file
     */
    public String getType(){
        return "File";
    }


    @Override
    /**
     *
     *
     * @return La représentation de la file. (affichage terminal)
     */
    public char getRepresentation() {
        return 'Q';
    }
}