import java.util.ArrayList;
import java.util.Objects;

public class Register {

    private Object value;
    private String name ;
    private static ArrayList<Register> instances = new ArrayList<>(); //pour pouvoir rechercher les registre deja créés dans d'autres classes



    public Register(Object value,String name) {
        this.value = value;
        this.name = name ;
        instances.add(this);
    }


    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name=name;
    }


    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public static ArrayList<Register> getAllRegistersInstances(){
        return instances;
    }

    public static Register findRegisterByName(String name){
        for(Register instance : instances){
            if(instance.name.equals(name)){
                return instance;
            }
        }
        System.err.println("Le registre "+name+" n'existe pas");
        return null;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Register)) {
            return false;
        }
        Register oj = (Register) o;
        return Objects.equals(value, oj.value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}