import java.util.ArrayList;

/**
 * Un fichier est un espace de stockage possédant un identifiant et une liste de valeurs.
 */
public class File extends Entity {

    private int id;
    private Point coord;
    private int pointeur; 
    private ArrayList<Object> file;
    private static ArrayList<File> instances = new ArrayList<>();

    /**
     * Constructeur de la classe File.
     * Initialise un fichier avec un id et rajoute l'instance à la liste des instances.
     * @param id
     */
    public File(int id) {
        this.id = id;
        this.pointeur = 0;
        this.file = new ArrayList<>();
        instances.add(this);
    }

    /**
     * Constructeur de la classe File.
     * Initialise un fichier avec un id et des coordonnées représenté par un objet de type Point.
     * @param id
     * @param coord
     */
    public File(int id, Point coord) {
        this.id = id;
        this.coord = coord;
        this.pointeur = 0;
        this.file = new ArrayList<>();
        instances.add(this);
    }

    /**
     * Renvoie l'identifiant du fichier.
     * 
     * @return L'identifiant du fichier.
     * 
     * @pure
     */
    public int getId() {
        return id;
    }

    /**
     * Renvoie le pointeur du fichier.
     * 
     * @return Le pointeur du fichier.
     * 
     * @pure
     */
    public int getPointeur() {
        return pointeur;
    }

    /**
     * Modifie les coordonnées du fichier.
     * 
     * @param coord Les nouvelles coordonnées du fichier.
     * 
     * @pure
     */
    public Point getCoord() {
        return coord;
    }

    /**
     * Renvoie la taille du fichier.
     * 
     * @return La taille du fichier.
     * 
     * @pure
     */
    public int getSize() {
        return file.size();
    }

    /**
     * Ajoute une valeur à la fin du fichier.
     * 
     * @param value
     */
    public void add(Object value) {
        file.add(value);
    }

    /**
     * Supprime la valeur pointée par le pointeur du fichier.
     * 
     * @return La valeur supprimée ou null si le fichier est vide.
     */
    public Object remove() {
        if (!isEmpty()) {
            int temp = pointeur;
            if (pointeur > 0){
                pointeur--;
            } else pointeur = 0;
            return this.file.remove(temp);
        }
        return null;
    }

    /**
     * Renvoie la valeur pointée par le pointeur du fichier.
     * 
     * @return La valeur pointée par le pointeur du fichier.
     */
    public void setPointer(int index) {
        if ((pointeur + index) < 0){
            return;
        } else if ((pointeur + index) >= file.size()){
            for (int i = 0; i < index; i++){
                file.add(null);
            }
        }
        pointeur += index;
    }

    /**
     * Renvoie true si le fichier est vide, false sinon.
     * 
     * @return true si le fichier est vide, false sinon.
     * 
     * @pure
     */
    public boolean isEmpty() {
        return file.isEmpty();
    }

    /**
     * Renvoie la valeur pointée par le pointeur du fichier et modifie le pointeur.
     * 
     * @return La valeur pointée par le pointeur du fichier.
     */
    public Object getValue() {
        if (isEmpty()) {
            throw new IllegalStateException("Le fichier est vide");
        }
        pointeur ++;
        return file.get(pointeur - 1);
    }

    /**
     * Affiche le contenu du fichier ainsi que la valeur pointée par le pointeur.
     * Affiche "Le fichier est vide." si le fichier est vide. 
     * 
     * @pure
     */
    public void afficherFile(){
        System.out.println("Contenu du fichier " + getId() + " : ");
        if (file.isEmpty()) {
            System.out.println("Le fichier est vide.");
        } else {
            System.out.println("Valeur pointée : " + file.get(pointeur));
            System.out.println(file.toString());
        }
    }

    /**
     * Chercher un fichier avec l'id spécifié dans toutes les instances de Fichier créés.
     * 
     * @param id L'identifiant du fichier que l'on recherche.
     * @return L'instance de Fichier avec l'id spécifié, null s'il n'existe pas.
     * 
     * @pure
     */
    public static File findFileById(int id){
        for(File instance : instances){
            if(instance.getId() == id){
                return instance;
            }
        }
        return null;
    }

    /**
     * Renvoie true si un fichier avec l'id spécifié existe, false sinon.
     * 
     * @return True si un fichier avec l'id spécifié existe, false sinon.
     * 
     * @pure
     */
    public static boolean existe(int id){
        if(findFileById(id) != null) return true;
        return false;
    }

    /**
     * Renvoie le type du Fichier.
     * 
     * @return Le type du Fichier.
     * 
     * @pure
     */
    public String getType(){
        return "Fichier";
    }

    /**
     * Renvoie la représentation du Fichier.
     * 
     * @return La représentation du Fichier.
     * 
     * @pure
     */
    public char getRepresentation() {
        return 'F';
    }

}