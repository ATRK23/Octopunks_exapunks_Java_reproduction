//import java.util.ArrayList;
import java.util.HashSet;

public class Piece {
    private String name;
    private int taille;
    private PieceType type;
    private HashSet<Entity> entities;
    private Entity[][] grid;

    public Piece(String name, int taille, PieceType type){
        this.name = name;
        this.taille = taille;
        this.type = type;
        entities = new HashSet<>();
        this.grid = new Entity[taille][taille];
    }

    public void afficherPiece(){
        for(int i = 0; i<taille;i++){
            for(int j = 0; j<taille; j++){
                System.out.print("[");
                if(grid[i][j] != null){
                    System.out.print(grid[i][j].getRepresentation()/*+" "+grid[i][j].getName()*/);
                } else {
                    System.out.print("_");
                }
                System.out.print("]");
            }
            System.out.println();
        }
    }

    public String getName(){
        return name;
    }

    public int getTaille(){
        return taille;
    }

    public PieceType getType(){
        return type;
    }

    public boolean ajouterEntity(Entity e, Point coord){
        for(Entity en : entities){
            if (e.equals(en)){
                throw new IllegalArgumentException("Entité deja présente dans la pièce");
            } 
        }
        if (grid[coord.getX()][coord.getY()] != null) {
            throw new IllegalArgumentException("Il y a deja une entité à ces coordonnées");
        } else {
            grid[coord.getX()][coord.getY()] = e;
            return entities.add(e);
        }
    }

    public boolean retirerEntity(Entity e){
        if(entities.contains(e)){
            grid[e.getCoord().getX()][e.getCoord().getY()] = null;
            return entities.remove(e);
        }
        return false;
    }


}
