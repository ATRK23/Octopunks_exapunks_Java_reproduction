import java.util.ArrayList;

/**
 * Une instruction est une commande qui peut être exécutée par un robot.
 * Elle est caractérisée par un nom et une liste d'arguments.
 */
public class Instruction {

    private String name;
    private ArrayList<String> arguments;
    private Robot robot;

    /**
     * Constructeur de la classe Instruction.
     * Initialise une instruction avec un nom et une liste d'arguments vide.
     * 
     * @param name Le nom de l'instruction.
     */
    public Instruction(String name, Robot robot) {
        this.name = name;
        this.arguments = new ArrayList<>();
        this.robot = robot;
    }

    /**
     * Constructeur de la classe Instruction.
     * Initialise une instruction avec un nom à partir d'une liste d'arguments donnés.
     * 
     * @param name Le nom de l'instruction.
     * @param arguments La liste d'arguments de l'instruction.
     */
    public Instruction(String name, ArrayList<String> arguments, Robot robot) {
        this.name = name;
        this.arguments = new ArrayList<>(arguments);
        this.robot = robot;
    }

    /**
     * Renvoie le nom de l'instruction.
     * 
     * @return Le nom de l'instruction.
     * 
     * @pure
     */
    public String getName() {
        return name;
    }
    
    /**
     * Renvoie la liste des arguments de l'instruction.
     * 
     * @return La liste des arguments de l'instruction.
     * 
     * @pure
     */
    public ArrayList<String> getArguments() {
        return arguments;
    }

    /**
     * Renvoie le robot qui va executer l'instruction
     * @return robot qui va executer l'instruction
     */
    public Robot getRobot(){
        return robot;
    }

    /**
     * Renvoie l'argument à l'indice i de la liste des arguments.
     * 
     * @param i L'indice de l'argument.
     * @return L'argument à l'indice i de la liste des arguments.
     * 
     * @throws IndexOutOfBoundsException Si l'indice est invalide.
     * 
     * @pure
     */
    public String getArgument(int i) {
        if (i < 0 || i >= arguments.size()) {
            throw new IndexOutOfBoundsException("L'indice est invalide");
        }
        return this.arguments.get(i);
    }

    /*public Register getRegisterA() {
        switch(this.name) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
            case "COPY":  
                Register r = this.robot.getRegister(arguments.get(0));
                return r;     
            default:
                return null;
        }
    }  */

    /**
     * Renvoie un Register ou un int ou un file en fonction du premier argument de l'instruction
     * @return  Un Register ou un Int ou un File
     */
    public Object getArgumentA(){
        switch(this.name) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
            case "COPY":
            case "LINK":
                String arg = arguments.get(0);
                switch(arg){
                    case "T":
                    case "X":
                        Register r = this.robot.getRegister(arg);
                        return r;
                    default:
                        int n=0;
                        try {
                            n = Integer.parseInt(arg);
                        } catch (NumberFormatException e){
                            throw new IllegalArgumentException("Premier argument invalide "+ arg +" pour l'instruction "+this.getName());
                        }
                        if(File.existe(n)){
                            File f = File.findFileById(n);
                            return f;
                        }
                        return n;
                }    
            default:
                return null;
        }
    }

    /**
     * Renvoie un Register ou un int en fonction du second argument de l'instruction
     * @return  Un Register ou un Int ou un File
     */
    public Object getArgumentB(){
        switch(this.name) {
            case "ADDI":
            case "SUBI":
            case "MULI":
            case "DIVI":
            case "MODI":
            case "COPY":
                String arg = arguments.get(1);
                switch(arg){
                    case "T":
                    case "X":
                        Register r = this.robot.getRegister(arg);
                        return r;
                    default:
                        int n=0;
                        try {
                            n = Integer.parseInt(arg);
                        } catch (NumberFormatException e){
                            throw new IllegalArgumentException("Premier argument invalide "+ arg +" pour l'instruction "+this.getName());
                        }
                        if(File.existe(n)){
                            File f = File.findFileById(n);
                            return f;
                        }
                        return n;
                }    
            default:
                return null;
        }
    }

    /*public Register getRegisterB() {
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
    }*/

    public File getFile(){
        switch(this.name){
            case "DROP":
                File f = this.getRobot().getFile();
                return f;
            case "GRAB":
                int n =-1;
                try {
                    n = Integer.parseInt(arguments.get(0));
                } catch (NumberFormatException e){
                    throw new IllegalArgumentException("Premier argument invalide "+ arguments.get(0) +" pour l'instruction "+this.getName());
                }
                if(File.existe(n)){
                    File f2 = File.findFileById(n);
                    return f2;
                }
                return null;
            default:
                return null;
        }
    }

    public Register getSourceRegister() {
        switch(this.name) {
            case "COPY":
                Register r = this.robot.getRegister(arguments.get(0));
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
                Register r = this.robot.getRegister(arguments.get(2));
                return r;     
            case "COPY":
                Register r2 = this.robot.getRegister(arguments.get(1));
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
