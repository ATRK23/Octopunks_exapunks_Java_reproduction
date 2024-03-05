import java.util.ArrayList;

public class Level {
    private int id;
    private ArrayList<Piece> pieces; 
    
    public Level(int id){
        this.id = id;
        this.pieces = new ArrayList<>();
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
        if (pieces.isEmpty()) {
            System.out.println("Le niveau est vide.");
            return;
        }

        for(int i=0; i<pieces.size();i++){ //afficher les pieces et les link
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

        //afficher les registres
        System.out.println();
        System.out.println();
        System.out.println("__________Registres__________ :"); //mise en page
        System.out.println();

        for(Piece p : pieces){ //Pour toutes les pieces dans ce niveau
            for(Entity e : p.getEntities()){ // On regarde toutes les entités dans cette piece
                if(e instanceof Robot){ // Si c'est un robot,
                    Robot r = (Robot) e; // on cast
                    for(Register re : r.getRegisters()){ // et pour tous les registres dans ce robot
                        if(re.getName().equals("F")){
                            System.out.print(re.getName()+" = ");
                            if(re.getValue()==null){
                                System.out.print("Aucun ; ");
                            } else {
                                System.out.print(re.getValue()+" ; ");
                            }
                        } else {
                            System.out.print(re.getName()+" = "+re.getValue()+" ; "); //on affiche son nom = sa valeur
                        }
                    }
                }
            }
        }
        System.out.println(" ");

    }

    public ArrayList<Robot> getAllRobotsInLevel(){
        ArrayList<Robot> res = new ArrayList<>();
        for(Piece p : pieces){
            for(Robot r : p.getListRobotDansPiece()){
                res.add(r);
            }
        }
        return res;
    }


}
