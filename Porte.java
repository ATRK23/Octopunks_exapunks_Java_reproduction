public class Porte extends Entity{

    private String name;
    private int linkNumber;
    private boolean estOuverte;
    private Point coord;
    private Porte lien;

    public Porte(String name, int linkNumber, Point coord, Porte lien1){ // lien = l'autre porte  
        this.name = name;
        this.coord = coord;
        lien = lien1;
        this.linkNumber=linkNumber;
        estOuverte = true; //ouverte par defaut
   }

    public Porte(String name, int linkNumber, Point coord){
        this.name = name;
        this.coord = coord;
        this.linkNumber=linkNumber;
        estOuverte = false; // fermée car pas encore de lien avec une autre porte
        lien = null;

    }

    public String getName(){
        return name;
    }

    public Point getCoord(){
        return coord;
    }

    public Porte getLien(){
        return lien;
    }

    public int getlinkNumber(){
        return linkNumber;
    }

    public boolean getStatut(){
        return estOuverte;
    }

    public void changeStatus(){
        estOuverte = !estOuverte;
    }

    public boolean setLien(Porte p){
        if(!(p instanceof Porte)){
            throw new IllegalArgumentException("Argument n'est pas une Porte");
        }
        if(p.getLien() != null){
            throw new IllegalArgumentException("La porte spécifiée à déja un autre lien");
        }
        this.lien = p;
        p.lien = this;
        return true;
    }

    public void removeLien(Porte p){
        if(this.lien != null) p.lien = null;
        this.lien = null;
    }

    char getRepresentation() { //affichage terminal
        return 'P';
    }
}
