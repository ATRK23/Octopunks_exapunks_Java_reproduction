import java.util.Objects;

public class Register {

    private Object value;
    private String name ;



    public Register(Object value,String name) {
        this.value = value;
        this.name = name ;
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