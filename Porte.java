public class Porte extends Entity{

    private String name;
    private int linkNumber, oldLinkNumber;
    private boolean estOuverte;
    private Point coord1, coord2;
    private Piece piece1, piece2;

    public Porte(String name, int linkNumber, Piece piece1, Point coord1, Piece piece2, Point coord2){
        if(piece1.equals(piece2)){
            throw new IllegalArgumentException("Les deux sorties de porte ne peuvent pas être dans la même pièce");
        }
        
        this.name = name;
        this.piece1=piece1;
        this.coord1= coord1;
        this.piece2=piece2;
        this.coord2=coord2;
        this.linkNumber=linkNumber;
        this.oldLinkNumber = -1;
        estOuverte = true; //ouverte par defaut

        piece2.ajouterEntity(this, coord2);
        piece1.ajouterEntity(this, coord1); //on ajoute directement les 2 sorties de porte à leurs piece respectives
        
   }


    public String getName(){
        return name;
    }

    public Piece getPiece1(){
        return piece1;
    }

    public Piece getPiece2(){
        return piece2;
    }

    public Piece getPieceDestination(Piece currentPiece){
        if (currentPiece.equals(piece1)){
            return piece2;
        } else if (currentPiece.equals(piece2)){
            return piece1;
        } else {
            throw new IllegalArgumentException("La pièce ne corresspond pas aux pièeces desservies par la porte");
        }
    }

    public Point getCoordDestination(Piece currentPiece){
        if (currentPiece.equals(piece1)){
            return coord2;
        } else if (currentPiece.equals(piece2)){
            return coord1;
        } else {
            throw new IllegalArgumentException("La pièce ne corresspond pas aux pièeces desservies par la porte");
        }
    }

    public Point getCoord1(){
        return coord1;
    }

    public Point getCoord2(){
        return coord2;
    }

    public int getlinkNumber(){
        return linkNumber;
    }

    public int getOldLinkNumber(){
        return oldLinkNumber;
    }

    public boolean getStatut(){
        return estOuverte;
    }

    public void changeStatus(){
        estOuverte = !estOuverte;
    }

    char getRepresentation() { //affichage terminal
        return 'P';
    }

    public void setLinkNumber(int a){
        this.linkNumber=a;
    }

    public void setOldLinkNumber(int a){
        this.oldLinkNumber = a;
    }
}
