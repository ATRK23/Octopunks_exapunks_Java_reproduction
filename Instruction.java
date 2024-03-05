import java.util.ArrayList;
public class Instruction {
    private String name;
    private ArrayList<String> arguments;

    public Instruction(String name) {
        this.name = name;
        this.arguments = new ArrayList<>();
    }

    public Instruction(String name, ArrayList<String> arguments) {
        this.name = name;
        this.arguments = new ArrayList<>(arguments);
    }

    public String getName() {
        return name;
    }
    
    public ArrayList<String> getArguments() {
        return arguments;
    }
    public String getArgument(int i) {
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
                Register r = Register.findRegisterByName(arguments.get(0));
                return r;     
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
            Register r = Register.findRegisterByName(arguments.get(1));
            return r;     
            default:
                return null;
        }
    }

    public Register getSourceRegister() {
        switch(this.name) {
            case "COPY":
                Register r = Register.findRegisterByName(arguments.get(0));
                return r;     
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
                Register r = Register.findRegisterByName(arguments.get(2));
                return r;     
            case "COPY":
                Register r2 = Register.findRegisterByName(arguments.get(1));
                return r2;     
            default:      
                return null;          
        }
    }
    public int getLinkNumber() {
        if (name.equals("LINK")) {
            if (arguments.size() != 1) {
                throw new IllegalArgumentException("LINK doit avoir un seul argument");
            }
            String arg = arguments.get(0);
            try {
                int value = Integer.parseInt(arg);
                return value;
            } catch (NumberFormatException e) {
                System.err.println("l'argument n'est pas un entier");
            }
        }
        throw new IllegalStateException("getLinkNumber() peut être utilisé seulement pour la commande LINK");
    }

    /*permet d'afficher l'instruction*/
    public String toString() {
        String result = name + " ";
        for (String arg : arguments) {
            result+= arg.toString() + " ";
        }
        return result;
    }
}
