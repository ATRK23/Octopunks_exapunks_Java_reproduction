public abstract class Entity {
    private String name;
    private Point coord;
    abstract char getRepresentation(); //affichage terminal

    public String getName(){
        return name;
    }

    public Point getCoord(){
        return coord;
    }

    public int getX(){
        return getCoord().getX();
    }

    public int getY(){
        return getCoord().getY();
    }

    public void setCoord(Point coord){
        this.coord = coord;
    }
}
