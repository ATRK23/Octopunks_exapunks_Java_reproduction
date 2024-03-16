import java.util.ArrayList;
import java.util.HashSet;

/**
 * Une pièce est un espace de jeu dans lequel se trouvent des entités.
 * Elle est caractérisée par un nom, une taille (dans Octopunks 5x5), un type et une liste des entités qui s'y 
 * trouvent.
 */
public class Piece {

    private String name;
    private int taille;
    private PieceType type;
    private HashSet<Entity> entities;
    private Entity[][] grid;

    /**
     * Constructeur de la classe Piece.
     * Initialise une pièce avec un nom, une taille, un type et une liste d'entités vide.
     * 
     * @param name Le nom de la pièce.
     * @param taille La taille de la pièce.
     * @param type Le type de la pièce.
     */
    public Piece(String name, int taille, PieceType type){
        this.name = name;
        this.taille = taille;
        this.type = type;
        entities = new HashSet<>();
        this.grid = new Entity[taille][taille];
    }

    /**
     * Affiche la pièce dans le terminal.
     */
    public void afficherPiece(){
        for(int i = 0; i < taille; i++){
            for(int j = 0; j < taille; j++){
                System.out.print("[");
                if(grid[i][j] != null){
                    Entity e = grid[i][j];
                    System.out.print(e.getRepresentation()/*+" "+grid[i][j].getName()*/);
                    if(e instanceof Robot){
                        Robot r = (Robot) e;
                        System.out.print("-"+r.getName());
                        if(r.getFile()!=null){
                            System.out.print("("+r.getFile().getId()+")");
                        }
                    }
                    if(e instanceof File){
                        File f = (File) e;
                        System.out.print("("+f.getId()+")");
                    }
                } else {
                    System.out.print("_");
                }
                System.out.print("]");
            }
            System.out.println();
        }
    }

    /**
     * Renvoie le nom de la pièce.
     * 
     * @return Le nom de la pièce.
     * 
     * @pure
     */
    public String getName(){
        return name;
    }

    /**
     * Renvoie la taille de la pièce.
     * 
     * @return La taille de la pièce.
     * 
     * @pure
     */
    public int getTaille(){
        return taille;
    }

    /**
     * Renvoie le type de la pièce.
     * 
     * @return Le type de la pièce.
     * 
     * @pure
     */
    public PieceType getType(){
        return type;
    }

    /**
     * Ajoute une entité à la pièce aux coordonnés spécifiés.
     * 
     * @param e L'entité à ajouter.
     * @param coord Les coordonnées où placer l'entité dans la pièce.
     * 
     * @return true si l'entité a bien été ajoutée, false sinon.
     * 
     * @throws IllegalArgumentException Si l'entité est null, si elle est déjà présente dans la pièce ou si
     * il y a déjà une entité aux coordonnées spécifiées.
     */
    public boolean ajouterEntity(Entity e, Point coord){
        if (e == null) {
            throw new IllegalArgumentException("L'entité ne peut pas être null");
        }
        for(Entity en : entities){
            if (e.equals(en)){
                throw new IllegalArgumentException("Entité deja présente dans la pièce");
            } 
        }
        if (grid[coord.getX()][coord.getY()] != null) {
            Point p = chercherDeLaPlace();
            grid[p.getX()][p.getY()] = e;
            return entities.add(e);
        } else {
            grid[coord.getX()][coord.getY()] = e;
            e.setCoord(coord);
            return entities.add(e);
        }
    }

    /**
     * Retire une entité de la pièce.
     * 
     * @param e L'entité à retirer.
     * 
     * @return true si l'entité a bien été retirée, false sinon.
     * 
     * @throws IllegalArgumentException Si l'entité est null.
     */
    public boolean retirerEntity(Entity e){
        if (e == null) {
            throw new IllegalArgumentException("L'entité ne peut pas être null");
        }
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

    /**
     * Déplace une entité dans la pièce.
     * 
     * @param e L'entité à déplacer.
     * @param coord Les nouvelles coordonnées de l'entité.
     * 
     * @return true si l'entité a bien été déplacée, false sinon.
     * 
     * @throws IllegalArgumentException Si l'entité est null, si elle n'est pas présente dans la pièce ou si
     * il y a déjà une entité aux nouvelles coordonnées.
     */
    public boolean deplacerEntity(Entity e, Point coord){
        if(!(entities.contains(e)) || e == null){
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

    /**
     * Renvoie la liste des entités de la pièce.
     * 
     * @return La liste des entités de la pièce.
     * 
     * @pure
     */
    public HashSet<Entity> getEntities(){
        HashSet<Entity> copy = new HashSet<>(entities);
        return copy;
    }

    /**
     * Renvoie une liste des robots dans la pièce.
     * 
     * @return La liste des robots dans la pièce.
     * 
     * @pure
     */
    public ArrayList<Robot> getListRobotDansPiece() {
        ArrayList<Robot> res = new ArrayList<>();
        for(Entity e : entities){
            if(e instanceof Robot){
                res.add((Robot) e);
            }
        }
        return res;
    }

    /**
     * Renvoie une liste des portes dans la pièce.
     * 
     * @return La liste des portes dans la pièce.
     * 
     * @pure
     */
    public ArrayList<Porte> getListPortesDansPiece() {
        ArrayList<Porte> res = new ArrayList<>();
        for(Entity e : entities){
            if(e instanceof Porte){
                res.add((Porte) e);
            }
        }
        return res;
    }

    /**
     * Renvoie une liste des portes dans la pièce.
     * 
     * @return La liste des portes dans la pièce.
     * 
     * @pure
     */
    public ArrayList<File> getListFilesDansPiece() {
        ArrayList<File> res = new ArrayList<>();
        for(Entity e : entities){
            if(e instanceof File){
                res.add((File) e);
            }
        }
        return res;
    }

    /**
     * Renvoie la première porte de la pièce c'est à dire la porte vers la pièce précédente.
     * 
     * @return La première porte de la pièce.
     * 
     * @pure
     */
    public Porte getPremierePorte() {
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

    /**
     * Recherche une place vide dans la pièce.
     * 
     * @return Les coordonnées d'une place vide dans la pièce, null si la pièce est pleine.
     */
    public Point chercherDeLaPlace() { 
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
