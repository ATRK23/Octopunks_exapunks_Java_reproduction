public class Porte extends Entity{

    private String name;
    private int label;
    private boolean estOuverte;
    private Point coord;
    private Porte lien;

    public Porte(String name, int label, Point coord, Porte lien1){ // lien = l'autre porte  
        this.name = name;
        this.coord = coord;
        lien = lien1;
        this.label=label;
        estOuverte = true; //ouverte par defaut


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

    public int getLabel(){
        return label;
    }

    public boolean getStatut(){
        return estOuverte;
    }

    char getRepresentation() {
        return 'P';
    }
}
