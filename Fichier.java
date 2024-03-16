import java.util.ArrayList;
import java.util.List;

/**
 * Un Fichier est une entité qui possède un identifiant et une liste de valeurs.
 * Elle se trouve dans une pièce et possède des coordonnées.
 */
public class Fichier extends Entity {
    private int id;
    private List<Object> values;
    private int currentIndex;
    private Piece piece;
    private Point coord;
    private static ArrayList<Fichier> instances = new ArrayList<>();

    /**
     * Constructeur de la classe Fichier.
     * Initialise un Fichier vide avec un identifiant et une liste de valeurs.
     * 
     * @param id L'identifiant du Fichier.
     */
    public Fichier(int id) {
        this.id = id;
        this.values = new ArrayList<>();
        instances.add(this);
    }

    /**
     * Constructeur de la classe Fichier.
     * Initialise un Fichier avec un identifiant, une pièce et des coordonnées.
     * Ajoute le Fichier créé à la pièce correspondante.
     * 
     * @param id L'identifiant du Fichier.
     * @param piece La pièce dans laquelle se trouve le Fichier.
     * @param coord Les coordonnées du Fichier dans la pièce.
     * 
     * @throws IllegalArgumentException Si la pièce ou les coordonnées sont null.
     */
    public Fichier(int id, Piece piece, Point coord){
        if (piece == null || coord == null) {
            throw new IllegalArgumentException("Piece et coord ne peuvent pas être null");
        }
        this.id = id;
        this.values = new ArrayList<>();
        this.piece = piece;
        this.coord = coord;
        piece.ajouterEntity(this, coord);
        instances.add(this);
    }

    /**
     * Renvoie la pièce dans laquelle se trouve le Fichier.
     * 
     * @return La pièce dans laquelle se trouve le Fichier.
     * 
     * @pure
     */
    public Piece getPiece(){
        return piece;
    }

    /**
     * Renvoie les coordonnées du Fichier dans la pièce.
     * 
     * @return Les coordonnées du Fichier dans la pièce.
     * 
     * @pure
     */
    public Point getCoord(){
        return coord;
    }

    public void addValue(int index, Object value){
        if (index < 0 || index > currentIndex) {
            throw new IllegalArgumentException("Invalid index");
        }
        if (index == currentIndex) {
            currentIndex++;
        }
        values.add(index, value);
    }

    public Object getValue(int index){
        if (index < 0 || index >= currentIndex) {
            throw new IllegalArgumentException("Invalid index");
        }
        return values.get(index);
    }

    /**
     * Renvoie l'index de la valeur courante.
     * 
     * @return L'index de la valeur courante.
     * 
     * @pure
     */
    public int getCurrentIndex(){
        return currentIndex;
    }

    /**
     * Modifie l'index de la valeur courante.
     * 
     * @param currentIndex Le nouvel index de la valeur courante.
     * 
     * @throws IllegalArgumentException Si l'index est invalide.
     */
    public void setCurrentIndex(int currentIndex){
        if (currentIndex < 0 || currentIndex > this.currentIndex) {
            throw new IllegalArgumentException("Invalid index");
        }
        this.currentIndex = currentIndex;
    }

    /**
     * Renvoie l'identifiant du Fichier.
     * 
     * @return L'identifiant du Fichier.
     * 
     * @pure
     */
    public int getId(){
        return id;
    }

    /**
     * Renvoie la taille du Fichier.
     * 
     * @return La taille du Fichier.
     * 
     * @pure
     */
    public int size(){
        return values.size();
    }

    /**
     * Renvoie la liste des valeurs du Fichier.
     * 
     * @return La liste des valeurs du Fichier.
     * 
     * @pure
     */
    public List<Object> getValues(){
        return values;
    }

    /**
     * Renvoie la représentation du Fichier.
     * 
     * @return Le caractère représantant le Fichier.
     * 
     * @pure
     */
    char getRepresentation(){
        return 'F';
    }

    /**
     * 
     * @return Arraylist de toutes les instances de Fichier crées
     */
    public ArrayList<Fichier> getInstances(){
        return instances;
    }

    /**
     * Chercher un fichier avec l'id spécifié dans toutes les instances de Fichier crées
     * @param id id à chercher
     * @return L'instance de Fichier avec l'id spécifié, null s'il n'existe pas
     */
    public static Fichier findFichierById(int id){
        for(Fichier instance : instances){
            if(instance.getId() == id){
                return instance;
            }
        }
        return null; //le fichier n'existe pas
    }

    /**
     *  Vérifie si un Fichier avec l'id spécifé existe
     * @param id id du Fichier à vérifier
     * @return vrai si il existe, non sinon
     */
    public static boolean existe(int id){
        if(findFichierById(id) != null) return true;
        return false;
    }
    
}

