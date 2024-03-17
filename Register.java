import java.util.ArrayList;

/**
 * Un registre est un espace de stockage possédant un nom et une valeur.
 */
public class Register {

    private int value;
    private String name;
    private static ArrayList<Register> instances = new ArrayList<>(); //pour pouvoir rechercher les registre deja créés dans d'autres classes

    /**
     * Constructeur de la classe Register.
     * Initialise un registre avec une valeur et un nom et rajoute l'instance à la liste des instances.
     * @param value
     * @param name
     */
    public Register(int value, String name) {
        this.value = value;
        this.name = name ;
        instances.add(this);
    }

    // /**
    //  * Constructeur de la classe Register.
    //  * Initialise un registre avec un fichier et un nom et rajoute l'instance à la liste des instances.
    //  * @param file
    //  * @param name
    //  */
    // public Register(File file, String name) {
    //     this.value = file.getId();
    //     this.name = name;
    //     instances.add(this);
    // }

    /**
     * Renvoie le nom du registre.
     * 
     * @return Le nom du registre.
     */
    public String getName(){
        return name;
    }

    /**
     * Renvoie la valeur du registre.
     * 
     * @return La valeur du registre.
     */
    public int getValue() {
        return value;
    }

    /**
     * Modifie la valeur du registre.
     * 
     * @param value La nouvelle valeur du registre.
     */
    public void setValue(int value) {
        this.value = value;
    }

    /**
     * Renvoie la liste des instances de registre.
     * 
     * @return La liste des instances de registre.
     */
    public static ArrayList<Register> getAllRegistersInstances(){
        return instances;
    }

    /**
     * Renvoie l'instance de registre correspondant au nom donné.
     * 
     * @param name Le nom du registre que l'on recherche.
     * @return L'instance de registre correspondant au nom donné.
     */
    public static Register findRegisterByName(String name){
        for(Register instance : instances){
            if(instance.name.equals(name)){
                return instance;
            }
        }
        System.err.println("Le registre "+ name +" n'existe pas");
        return null;
    }

    /**
     * Vérifie si un registre de nom spécifié existe
     * @param name nom du registre à chercher
     * @return vrai s'il existe, non sinon
     */
    public boolean existe(String name){
        if(findRegisterByName(name) != null) return true;
        return false;
    }
}