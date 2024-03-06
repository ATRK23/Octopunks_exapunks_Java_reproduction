/**
 * Un point est un objet qui possède deux coordonnées x et y représenté par des entiers.
 * Il sert d'unité universelle pour les coordonnées d'un objet ou d'une entité.
 */
public class Point {
    
    int x;
    int y;

    /**
     * Constructeur de la classe Point.
     * Initialise les coordonnées x et y du point.
     * 
     * @param x
     * @param y
     */
    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * Retourne la coordonnée x du point.
     * 
     * @return La coordonnée x
     */
    public int getX(){
        return x;
    }

    /**
     * Retourne la coordonnée y du point.
     * 
     * @return La coordonnée y
     */
    public int getY(){
        return y;
    }

    /**
     * Modifie la coordonnée x du point.
     * 
     * @param x
     */
    public void setX(int x){
        this.x = x;
    }

    /**
     * Modifie la coordonnée y du point.
     * 
     * @param y
     */
    public void setY(int y){
        this.y = y;
    }
}
