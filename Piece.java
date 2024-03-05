import java.util.ArrayList;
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
                    Entity e = grid[i][j];
                    System.out.print(e.getRepresentation()/*+" "+grid[i][j].getName()*/);
                    if(e instanceof Robot){
                        Robot r = (Robot) e;
                        if(r.getFile()!=null){
                            System.out.print("("+r.getFile().getId()+")");                        }
                        }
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
            e.setCoord(coord);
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

    //méthode secondaire, ne pas utiliser seule (car il faut aussi veiller a bien modifier les coordonnées de l'entité supprimée)
    public void retirerEntityCoord(Point coord){ // retirer l'entité aux coordonnées spécifiées
        int x = coord.getX(), y=coord.getY();
        grid[x][y]=null;
        return;
    }

    //deplacer une entité dans la même piece
    public boolean deplacerEntity(Entity e, Point coord){
        if(!(entities.contains(e))){
            throw new InternalError("Impossible de deplacer une entité qui n'existe pas dans la pièce");
        } else {
            Point oldCoord = e.getCoord();
            int newX=coord.getX(), newY=coord.getY();
            if (grid[coord.getX()][coord.getY()] != null) {
                throw new IllegalArgumentException("Il y a deja une entité à ces coordonnées");
            } else {
                grid[coord.getX()][coord.getY()] = e;
                //return entities.add(e);
                e.getCoord().setX(newX); //ca marche car getCoord renvoie une instance de Point et non pas une valeur
                e.getCoord().setY(newY);
                grid[oldCoord.getX()][oldCoord.getY()] = null;
                return true;
            }
        }
    }


    public HashSet<Entity> getEntities(){
        HashSet<Entity> copy = new HashSet<>(entities);
        return copy;
    }

    public ArrayList<Robot> getListRobotDansPiece(){
        ArrayList<Robot> res = new ArrayList<>();
        for(Entity e : entities){
            if(e instanceof Robot){
                res.add((Robot) e);
            }
        }
        return res;
    }

    public ArrayList<Porte> getListPortesDansPiece(){
        ArrayList<Porte> res = new ArrayList<>();
        for(Entity e : entities){
            if(e instanceof Porte){
                res.add((Porte) e);
            }
        }
        return res;
    }

    //retourne la première porte dans la pièce (logiquement la porte qui la relie a la piece précedente si le Level à bien été crée dans l'ordre)
    public Porte getPorteDansPiece(){
        for(Entity e : entities){
            if(e instanceof Porte){
                return (Porte) e;
            }
        }
        return null;
    }


    //Validation de la pièce, pas terminé
    public boolean verifPiece(){
        if(this.getType().equals(PieceType.DEPART)){ // verifier qu'il y a bien UNE seule porte UN robot dans la pièce de départ
            int cpt1=0, cpt2=0;
            for(Entity e : entities){
                if(e instanceof Porte){
                    cpt1++;
                }
                if(e instanceof Robot){
                    cpt2++;
                }
            }
            if(cpt1 != 1 || cpt2 !=1){
                throw new InternalError("Il doit y avoir IMPERATIVEMENT UNE porte et UN robot dans la pièce de départ");
            }
        }

        if(this.getType().equals(PieceType.ARRIVEE)){ // verifier qu'il y a bien UNE seule porte et ZERO robot dans la pièce d'arrivée
            int cpt=0, cpt2=0;
            for(Entity e : entities){
                if(e instanceof Porte){
                    cpt++;
                }
                if(e instanceof Robot){
                    cpt2++;
                }
            }
            if(cpt != 1 || cpt2 != 0){
                throw new InternalError("Il doit y avoir IMPERATIVEMENT UNE porte et ZERO robot dans la pièce d'arrivée");
            }
        }

        return true;
    }

    //Renvoie la porte à prendre si on veut aller dans la pièce spécifié (seulement si c'est une piece adjacente)
    public Porte getPorteVersPiece(Piece piece){
        for(Entity e : entities){
            if(e instanceof Porte){
                Porte porte = (Porte) e;
                if((porte.getPiece1().equals(this) && porte.getPiece2().equals(piece)) || (porte.getPiece1().equals(piece) && porte.getPiece2().equals(this))) {
                    return porte;
                }
            }
        }
        return null;
    }

    public Point chercherDeLaPlace(){ //parcours toute la pièce jusqu'a trouver une place, renvoie null s'il n'y a plus de place
        for(int i = 0; i<taille;i++){
            for(int j=0;i<taille;j++){
                if(grid[i][j] == null){
                    return new Point(i, j);
                }
            }
        }
        return null;
    }

}
