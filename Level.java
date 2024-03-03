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
        if (pieces.isEmpty()) {
            System.out.println("Le niveau est vide.");
            return;
        }

        for(int i=0; i<pieces.size();i++){
            Piece currentPiece=pieces.get(i);
            System.out.println();
            System.out.println();
            System.out.println();

            if(i>0){ //on entre s'il il y a une piece précedent a celle ci
                Piece previousPiece = pieces.get(i-1);
                Porte porte = currentPiece.getPorteVersPiece(previousPiece);
                if(porte != null) {
                    System.out.println("LINK "+porte.getlinkNumber());
                    //System.out.println();
                } else {
                    throw new InternalError("Pas de link correspondant");
                }
            }
            currentPiece.afficherPiece();
            System.out.println(currentPiece.getName()+"   LINK -1");
        }
    }




}
