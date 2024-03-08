/**
 * Un objet de type Entity est un objet qui possède un nom en chaîne de caractère 
 * et des coordonnées représenté par un objet de type Point.
 */
public abstract class Entity {

    private String name;
    private Point coord;

    /**
     * Représentation de l'entité en chaîne de caractère.
     * À redéfinir dans les sous classes d'Entity.
     */
    abstract char getRepresentation();

    /**
     * Renvoie le nom de l'entité.
     * 
     * @return Le nom de l'entité.
     * 
     * @pure
     */
    public String getName(){
        return name;
    }

    /**
     * Renvoie les coordonnés de l'entité.
     * 
     * @return Les coordonnées de l'entité.
     * 
     * @pure
     */
    public Point getCoord(){
        return coord;
    }

    /**
     * Renvoie la coordonné x de l'entité.
     * 
     * @return La coordonnée x de l'entité.
     * 
     * @pure
     */
    public int getX(){
        return getCoord().getX();
    }

    /**
     * Renvoie la coordonné y de l'entité.
     * 
     * @return La coordonnée y de l'entité.
     * 
     * @pure
     */
    public int getY(){
        return getCoord().getY();
    }

    /**
     * Modifie les coordonnées de l'entité.
     * 
     * @param coord Les nouvelles coordonnées de l'entité.
     */
    public void setCoord(Point coord){
        this.coord = coord;
    }
}
