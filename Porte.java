/**
 * Une porte est une entité qui relie deux pièces entre elles.
 * Elle possède un nom en chaîne de caractère, un numéro de liaison, un statut (ouverte ou fermée),
 * les deux pièces qu'elle relie et ses coordonnées dans chaque pièce.
 */
public class Porte extends Entity {

    private String name;
    private int linkNumber; 
    private int oldLinkNumber;
    private boolean estOuverte;
    private Point coord1;
    private Point coord2;
    private Piece piece1;
    private Piece piece2;

    /**
     * Constructeur de la classe Porte.
     * Initialise une porte ouverte avec un nom, un numéro de liaison, deux pièces et les coordonnées de chaque 
     * pièce.
     * 
     * @param name Le nom de la porte.
     * @param linkNumber Le numéro de liaison de la porte.
     * @param piece1 La première pièce desservie par la porte.
     * @param coord1 Les coordonnées de la porte dans la première pièce.
     * @param piece2 La deuxième pièce desservie par la porte.
     * @param coord2 Les coordonnées de la porte dans la deuxième pièce.
     * 
     * @throws IllegalArgumentException Si les deux pièces sont les mêmes.
     */
    public Porte(String name, int linkNumber, Piece piece1, Point coord1, Piece piece2, Point coord2){
        
        if(piece1.equals(piece2)){
            throw new IllegalArgumentException("Les deux sorties de porte ne peuvent pas être dans la même pièce");
        }
        
        this.name = name;
        this.piece1 = piece1;
        this.piece2 = piece2;
        this.coord1 = coord1;
        this.coord2 = coord2;
        this.linkNumber = linkNumber;
        this.oldLinkNumber = -1;
        estOuverte = true;

        //on ajoute directement les 2 sorties de porte à leurs piece respectives
        piece2.ajouterEntity(this, coord2);
        piece1.ajouterEntity(this, coord1); 
        
   }

    /**
     * Renvoie le nom de la porte.
     * 
     * @return Le nom de la porte.
     */
    public String getName(){
        return name;
    }

    /**
     * Renvoie la première pièce desservie par la porte.
     * 
     * @return La première pièce desservie par la porte.
     */
    public Piece getPiece1(){
        return piece1;
    }

    /**
     * Renvoie la deuxième pièce desservie par la porte.
     * 
     * @return La deuxième pièce desservie par la porte.
     */
    public Piece getPiece2(){
        return piece2;
    }

    /**
     * Renvoie la pièce qui est reliée par cette porte à la pièce passée en argument.
     * 
     * @param currentPiece La pièce de départ.
     * @return La pièce de destination de la pièce.
     * 
     * @throws IllegalArgumentException La pièce en argument ne correspond à aucune des pièces désservies 
     * par cette porte.
     */
    public Piece getPieceDestination(Piece currentPiece){
        if (currentPiece.equals(piece1)){
            return piece2;
        } else if (currentPiece.equals(piece2)){
            return piece1;
        } else {
            throw new IllegalArgumentException("La pièce ne corresspond pas aux pièces desservies par la porte");
        }
    }

    /**
     * Renvoie les coordonnées de la porte dans la pièce de destination.
     * 
     * @param currentPiece La pièce de départ.
     * @return Les coordonnées de la porte dans la pièce de destination.
     * 
     * @throws IllegalArgumentException La pièce en argument ne correspond à aucune des pièces désservies 
     * par cette porte.
     */
    public Point getCoordDestination(Piece currentPiece){
        if (currentPiece.equals(piece1)){
            return coord2;
        } else if (currentPiece.equals(piece2)){
            return coord1;
        } else {
            throw new IllegalArgumentException("La pièce ne corresspond pas aux pièces desservies par la porte");
        }
    }

    /**
     * Renvoie les coordonnées de la porte dans la pièce de départ.
     * 
     * @return Les coordonnées de la porte dans la pièce de départ.
     */
    public Point getCoord1(){
        return coord1;
    }

    /**
     * Renvoie les coordonnées de la porte dans la pièce d'arrivé.
     * 
     * @return Les coordonnées de la porte dans la pièce d'arrivé.
     */
    public Point getCoord2(){
        return coord2;
    }

    /**
     * Renvoie le numéro de liaison de la porte.
     * 
     * @return Le numéro de liaison de la porte.
     */
    public int getlinkNumber(){
        return linkNumber;
    }

    /**
     * Renvoie le numéro de liaison de la porte avant son utilisation.
     * 
     * @return Le numéro de liaison de la porte avant son utilisation.
     */
    public int getOldLinkNumber(){
        return oldLinkNumber;
    }

    /**
     * Donne le statut de la porte (ouverte ou fermée).
     * 
     * @return Le statut de la porte.
     */
    public boolean getStatut(){
        return estOuverte;
    }

    /**
     * Modifie le statut de la porte, si la porte était ouverte, elle se ferme et inversement.
     */
    public void changeStatus(){
        estOuverte = !estOuverte;
    }

    /**
     * Represente la porte par un caractère dans le terminal.
     * 
     * @return Le caractère représentant la porte.
     */
    char getRepresentation() {
        return 'P';
    }

    /**
     * Modifie le numéro de liaison de la porte.
     * 
     * @param a Le nouveau numéro de liaison de la porte.
     */
    public void setLinkNumber(int a){
        this.linkNumber = a;
    }

    /**
     * Modifie le numéro de liaison de la porte avant son utilisation.
     * 
     * @param a Le nouveau numéro de liaison de la porte avant son utilisation.
     */
    public void setOldLinkNumber(int a){
        this.oldLinkNumber = a;
    }
}
