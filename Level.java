import java.util.ArrayList;
//import java.util.HashSet;
import java.util.HashSet;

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

    public void afficherLevelold(){
        ArrayList<Piece> copy = new ArrayList<>(pieces);
        for(int i=0;i<pieces.size();i++){ // Mise en page
            System.out.println();
            System.out.println();
            System.out.println();

            Piece p = copy.get(i);
            if(!(p.getType().equals(PieceType.DEPART))){
                Piece p2 = copy.get(i-1);
                
                Porte porteP2 = p2.getPorteDansPiece();
                int link = porteP2.getlinkNumber();
                System.out.print("LINK "+link);
                System.out.println();
            }
            p.afficherPiece();
            System.out.print(p.getName());
        }
    }

    public void afficherLevel(){
        ArrayList<Piece> copy = new ArrayList<>(pieces);
        //Piece previousPiece = new Piece("temp", 999, PieceType.NONE);
        for(Piece p : copy){
            System.out.println();
            System.out.println();
            System.out.println();

            if(!(p.getType().equals(PieceType.DEPART))){
                int link;
                if(p.getType().equals(PieceType.NONE)){
                    link=p.getListPortesDansPiece().get(1).getlinkNumber();

                    
                }
                link=p.getPorteDansPiece().getlinkNumber();
                System.out.print("LINK "+link);
                System.out.println();
            }

            p.afficherPiece();
            System.out.print(p.getName());
            //previousPiece = p;
        }
    }


}
