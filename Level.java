import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Un Level représent un niveau du jeu.
 * Il est caractérisé par un identifiant et la liste des pièces qui le compose.
 */
public class Level {

    private int id;
    private ArrayList<Piece> pieces;
    private ArrayList<Robot> robotAExecuter;
    
    /**
     * Constructeur de la classe Level.
     * Initialise un niveau avec un identifiant et une liste de pièces vide.
     * 
     * @param id L'identifiant du niveau.
     */
    public Level(int id){
        this.id = id;
        this.pieces = new ArrayList<>();
        robotAExecuter=getAllRobotsInLevel();
    }

    /**
     * Renvoie l'identifiant du niveau.
     * 
     * @return L'identifiant du niveau.
     * 
     * @pure
     */
    public int getId(){
        return id;
    }

    /**
     * Ajoute une pièce au niveau.
     * 
     * @param p La pièce à ajouter.
     * @return true si la pièce a été ajoutée, false sinon.
     * 
     * @throws IllegalArgumentException Si la pièce est null.
     */
    public boolean addPiece(Piece p){
        if (p == null) {
            throw new IllegalArgumentException("La pièce ne peut pas être null");
        }
        for(Piece pi : pieces){
            if(p.equals(pi)){
                return false;
            }
        }
        return pieces.add(p);
    }

    /**
     * Retire une pièce du niveau.
     * 
     * @param p La pièce à retirer.
     * @return true si la pièce a été retirée, false sinon.
     * 
     * @throws IllegalArgumentException Si la pièce est null.
     */
    public boolean retirerPiece(Piece p){
        if (p == null) {
            throw new IllegalArgumentException("La pièce ne peut pas être null");
        }
        return pieces.remove(p);
    }

    /**
     * Renvoie une nouvelle instance des pièces du niveau.
     * 
     * @return La liste des pièces du niveau.
     * 
     * @pure
     */
    public ArrayList<Piece> getListPiece(){
        ArrayList<Piece> copy = new ArrayList<>(pieces);
        return copy;
    }


    public void pasRobot(Robot r){
        r.executePas();
    }


    public void pasAsynchrone(){
        Random random = new Random();

        if(robotAExecuter.isEmpty()){
            robotAExecuter = getAllRobotsInLevel(); //reset
        }
        List<Robot> robots = new ArrayList<>(robotAExecuter);
        List<Robot> robots2 = new ArrayList<>(robots); //Sinon ConcurrentModificationException
        for(Robot r : robots2){
            if(r.aFini()){
                robots.remove(r);
                robotAExecuter.remove(r);
            }
        }

        while(true && !robots.isEmpty()){
            int randomIndex = random.nextInt(robots.size());
            Collections.shuffle(robots);
            Robot randomRobot = robots.get(randomIndex);

            /*if(robots.size() > 1){
                robotAExecuter.remove(randomRobot);
            }*/
            robotAExecuter.remove(randomRobot);
            randomRobot.executePas();
            break; 
        }
        
    }

    public void runAsynchrone(){
        Random random = new Random();
        List<Robot> robots = getAllRobotsInLevel();
        Collections.shuffle(robots);

        while(!(robots.isEmpty())){
            List<Robot> robotsBis = new ArrayList<>(robots);
            Collections.shuffle(robotsBis);
            while(!(robotsBis.isEmpty())){
                int randomIndex = random.nextInt(robotsBis.size());
                Robot randomRobot = robotsBis.get(randomIndex); 
                if(randomRobot.aFini()){
                    robotsBis.remove(randomRobot);
                    robots.remove(randomRobot);
                } else {
                    randomRobot.executePas();
                    robotsBis.remove(randomRobot);
                }
            }
        }
    }



    /**
     * Mise en page, affiche le niveau en entier, Pieces, registres inclus
     */
    public void afficherLevel(){
        if (pieces.isEmpty()) {
            System.out.println("Le niveau est vide.");
            return;
        }
        System.out.println("=========================");
        System.out.println();
        System.out.println();
        for(int i = 0; i < this.pieces.size() ; i++){ //afficher les pieces et les link
            Piece currentPiece = this.pieces.get(i);

            if(i > 0){ //on entre s'il il y a une piece précedent a celle ci
                Piece previousPiece = pieces.get(i - 1);
                Porte porte = currentPiece.getPorteVersPiece(previousPiece);
                for (Entity e : currentPiece.getEntities()) {
                    if (e instanceof File) {
                        File fichier = (File) e;
                        System.out.println("Nom Fichier : " + fichier.getId() + "; ");
                    }
                }
                if(porte != null) {
                    System.out.println("LINK " + porte.getlinkNumber());
                } else {
                    throw new InternalError("Pas de link correspondant");
                }
                //System.out.print(porte.getlinkNumber());
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println("LINK " + porte.getlinkNumber());
                currentPiece.afficherPiece();
                System.out.print(currentPiece.getName() + "; ");
                continue;
            }
            currentPiece.afficherPiece();
            System.out.print(currentPiece.getName() + "; ");
        }

        //afficher les registres
        System.out.println();
            System.out.println();
            for(Piece p : pieces){ //Pour toutes les pieces dans ce niveau
                for(Entity e : p.getEntities()){ // On regarde toutes les entités dans cette piece
                    if(e instanceof Robot){ // Si c'est un robot,
                        Robot r = (Robot) e; // on cast
                        System.out.println("__________Registres "+ r.getName() +"__________ :"); //mise en page
                        for(Register re : r.getRegisters()){ // et pour tous les registres dans ce robot
                            if(re.getName().equals("F")){
                                System.out.print(re.getName()+" = ");
                                if(re.getValue() == 0){
                                    System.out.print("Aucun ; ");
                                } else {
                                    System.out.print(re.getValue()+" ; ");
                                }
                            } else {
                                System.out.print(re.getName() + " = " + re.getValue() + " ; "); //on affiche son nom = sa valeur
                            }
                        }
                        System.out.println();
                    }
                }
            }

            //Affichage des fichiers présents dans le niveau
            System.out.println();
            for (Piece p : pieces) {
                for (Entity e : p.getEntities()) {
                    if (e instanceof Robot) {
                        if (((Robot) e).getFile() != null) {
                            File fichier = ((Robot) e).getFile();
                            System.out.println("(Actuellement tenu par " + ((Robot) e).getName() + ")");
                            fichier.afficherFile();
                            System.out.println();
                        }
                    }
                    if (e instanceof File) {
                        File fichier = (File) e;
                        fichier.afficherFile();
                        System.out.println();
                    }   
                }
            }
            System.out.println(" ");System.out.println(" ");
        //}


       

    }

    /**
     * Renvoie tous les robots présents dans le niveau.
     * 
     * @return La liste des robots présents dans le niveau.
     * 
     * @pure
     */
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
