import java.util.ArrayList;
import java.util.List;

/**
 * Un File est une entité qui possède un identifiant et une liste de valeurs.
 * Elle se trouve dans une pièce et possède des coordonnées.
 */
public class File extends Entity {
    private int id;
    private List<Object> values;
    private int currentIndex;
    private Piece piece;
    private Point coord;
    private static ArrayList<File> instances = new ArrayList<>();

    /**
     * Constructeur de la classe File.
     * Initialise un File vide avec un identifiant et une liste de valeurs.
     * 
     * @param id L'identifiant du File.
     */
    public File(int id) {
        this.id = id;
        this.values = new ArrayList<>();
        instances.add(this);
    }

    /**
     * Constructeur de la classe File.
     * Initialise un File avec un identifiant, une pièce et des coordonnées.
     * Ajoute le File créé à la pièce correspondante.
     * 
     * @param id L'identifiant du File.
     * @param piece La pièce dans laquelle se trouve le File.
     * @param coord Les coordonnées du File dans la pièce.
     * 
     * @throws IllegalArgumentException Si la pièce ou les coordonnées sont null.
     */
    public File(int id, Piece piece, Point coord){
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
     * Renvoie la pièce dans laquelle se trouve le File.
     * 
     * @return La pièce dans laquelle se trouve le File.
     * 
     * @pure
     */
    public Piece getPiece(){
        return piece;
    }

    /**
     * Renvoie les coordonnées du File dans la pièce.
     * 
     * @return Les coordonnées du File dans la pièce.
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
     * Renvoie l'identifiant du File.
     * 
     * @return L'identifiant du File.
     * 
     * @pure
     */
    public int getId(){
        return id;
    }

    /**
     * Renvoie la taille du File.
     * 
     * @return La taille du File.
     * 
     * @pure
     */
    public int size(){
        return values.size();
    }

    /**
     * Renvoie la liste des valeurs du File.
     * 
     * @return La liste des valeurs du File.
     * 
     * @pure
     */
    public List<Object> getValues(){
        return values;
    }

    /**
     * Renvoie la représentation du File.
     * 
     * @return Le caractère représantant le File.
     * 
     * @pure
     */
    char getRepresentation(){
        return 'F';
    }

    /**
     * 
     * @return Arraylist de toutes les instances de file crées
     */
    public ArrayList<File> getInstances(){
        return instances;
    }

    /**
     * Chercher un fichier avec l'id spécifié dans toutes les instances de file crées
     * @param id id à chercher
     * @return L'instance de file avec l'id spécifié, null s'il n'existe pas
     */
    public static File findFileById(int id){
        for(File instance : instances){
            if(instance.getId() == id){
                return instance;
            }
        }
        return null; //le fichier n'existe pas
    }

    /**
     *  Vérifie si un file avec l'id spécifé existe
     * @param id id du file à vérifier
     * @return vrai si il existe, non sinon
     */
    public static boolean existe(int id){
        if(findFileById(id) != null) return true;
        return false;
    }
    
}

