import java.util.ArrayList;
public class Instruction {
    private String name;
    private ArrayList<Register> arguments;

    public Instruction(String name) {
        this.name = name;
        this.arguments = new ArrayList<>();
    }

    public Instruction(String name, ArrayList<Register> arguments) {
        this.name = name;
        this.arguments = arguments;
    }

    public String getName() {
        return name;
    }
    
    public ArrayList<Register> getArguments() {
        return arguments;
    }
    public Register getArgument(int i) {
        return this.arguments.get(i);
    }
    public Register getRegisterA() {
        switch(this.name) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
            case "COPY":    
                return this.getArgument(0);            
            default:
                return null;
        }
    }        
    public Register getRegisterB() {
        switch (this.name) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
            case "COPY":
                return getArgument(1);
            default:
                return null;
        }
    }

    public Register getSourceRegister() {
        switch(this.name) {
            case "COPY":
                return this.arguments.get(0); 
            default:                
                return null;
        }
    }
    public Register getDestRegister() {
        switch(this.name) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
                return getArgument(2); 
            case "COPY":
                return getArgument(1); 
            default:      
                return null;          
        }
    }
    /*public File getFile() */
    public int getLinkNumber() {
        if (name.equals("LINK")) {
            if (arguments.size() != 1) {
                throw new IllegalArgumentException("LINK doit avoir un argument");
            }
            Register arg = arguments.get(0);
            Object value = arg.getValue();
            if (value instanceof Integer) {
                return (int) value;
            } else {
                throw new IllegalArgumentException("l'argument doit être un Int");
            }
        } else {
            throw new IllegalStateException("getLinkNumber() peut être utilisé seulement pour la commande LINK");
        }
    }

    /*permet d'afficher l'instruction*/
    public String toString() {
        String result = name + " ";
        for (Register arg : arguments) {
            result+= arg.toString() + " ";
        }
        return result;
    }
    /*29/02/24 */
}
