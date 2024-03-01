import java.util.ArrayList;

public class Level {
    private int id;
    //private int nbPiece;
    private ArrayList<Piece> pieces;  
    
    public Level(int id){
        this.id = id;
        this.pieces = new ArrayList<>();
        //this.nbPiece= ;
    }

    public int getId(){
        return id;
    }


    public boolean addPiece(Piece p){
        for(Piece pi : pieces){
            if(p.equals(pi)){
                return false;
            }
        }
        return pieces.add(p);
    }

    public boolean retirerPiece(Piece p){
        return pieces.remove(p);
    }

    public ArrayList<Piece> getListPiece(){
        ArrayList<Piece> copy = new ArrayList<>(pieces);
        return copy;
    }

    public void afficherLevel(){
        ArrayList<Piece> copy = new ArrayList<>(pieces);
        for(int i=0;i<pieces.size();i++){ // Mise en page
            System.out.println();
            System.out.println();
            Piece p = copy.get(i);
            p.afficherPiece();
            System.out.print(p.getName());
        }
    }
}
