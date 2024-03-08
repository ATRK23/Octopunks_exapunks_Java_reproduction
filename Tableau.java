import java.util.ArrayList;

public class Tableau extends Fichier {
    
    private int pointeur;
    private ArrayList<Object> list;
    
    public Tableau(int id) {
        super(id);
        this.pointeur = 0;
        this.list = new ArrayList<>();
    }

    public Tableau(int id, Piece piece, Point coord) {
        super(id, piece, coord);
        this.pointeur = 0;
        this.list = new ArrayList<>();
    }

    public void addValue(Object value) {
        list.add(pointeur, value);
        pointeur++;
    }

    public void removeValue() {
        if (!list.isEmpty()) {
            list.remove(pointeur);
        }
    }

    public Object get() {
        return list.get(pointeur);
    }

    public void seek(int i){
        if ((pointeur - i) < 0) {
            pointeur = 0;
        }
        if ((pointeur + i) > list.size()) {
            pointeur = list.size();
        }
        pointeur += i;
    }

}
