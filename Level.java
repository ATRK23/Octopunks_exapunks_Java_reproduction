import java.util.ArrayList;
//import java.util.HashSet;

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
            System.out.println();

            Piece p = copy.get(i);
            if(!(p.getType().equals(PieceType.DEPART))){
                Piece p2 = copy.get(i-1);
                if(p2.getType().equals(PieceType.NONE)){
                    int cpt=0;
                    while (cpt == 0) {
                        p2.retirerEntity(p2.getPorteDansPiece());
                        cpt++; 
                    }
                }
                Porte porteP2 = p2.getPorteDansPiece();
                int link = porteP2.getlinkNumber();
                System.out.print("LINK "+link);
                System.out.println();
            }
            p.afficherPiece();
            System.out.print(p.getName());
        }
    }
}
