import java.util.ArrayList;

public class File extends Entity {

    private int id;
    private Point coord;
    private int pointeur; 
    private ArrayList<Object> file;
    private static ArrayList<File> instances = new ArrayList<>();

    public File(int id) {
        this.id = id;
        this.pointeur = 0;
        this.file = new ArrayList<>();
        instances.add(this);
    }

    public File(int id, Point coord) {
        this.id = id;
        this.coord = coord;
        this.pointeur = 0;
        this.file = new ArrayList<>();
        instances.add(this);
    }

    public int getId() {
        return id;
    }

    public int getPointeur() {
        return pointeur;
    }

    public Point getCoord() {
        return coord;
    }

    public int getSize() {
        return file.size();
    }

    public void add(Object value) {
        file.add(value);
    }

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

    public boolean isEmpty() {
        return file.isEmpty();
    }

    public Object getValue() {
        if (isEmpty()) {
            throw new IllegalStateException("Le fichier est vide");
        }
        pointeur ++;
        return file.get(pointeur - 1);
    }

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
     * Chercher un fichier avec l'id spécifié dans toutes les instances de Fichier crées
     * @param id id à chercher
     * @return L'instance de Fichier avec l'id spécifié, null s'il n'existe pas
     */
    public static File findFileById(int id){
        for(File instance : instances){
            if(instance.getId() == id){
                return instance;
            }
        }
        return null; //le fichier n'existe pas
    }

    public static boolean existe(int id){
        if(findFileById(id) != null) return true;
        return false;
    }

    public String getType(){
        return "Fichier";
    }

    public char getRepresentation() {
        return 'F';
    }

}