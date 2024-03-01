//import java.util.ArrayList;
import java.util.HashSet;

public class Level {
    private int id;
    //private int nbPiece;
    private HashSet<Piece> pieces;  
    
    public Level(int id){
        this.id = id;
        this.pieces = new HashSet<>();
        //this.nbPiece= ;
    }

    public int getId(){
        return id;
    }


    public boolean addPiece(Piece p){
        return pieces.add(p);
    }

    public boolean retirerPiece(Piece p){
        return pieces.remove(p);
    }

    public HashSet<Piece> getSetPiece(){
        HashSet<Piece> copy = new HashSet<>(pieces);
        return copy;
    }

    public void afficherLevel(){
        for(Piece p : this.getSetPiece()){ // Mise en page
            System.out.println();
            System.out.println();
            p.afficherPiece();
            System.out.print(p.getName());
        }
    }
}
