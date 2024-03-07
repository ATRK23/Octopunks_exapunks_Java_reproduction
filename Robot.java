import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Iterator;


public class Robot implements Cloneable {
    private List<Register> registers;  
    private List<Instruction2> instructions; 
    private Host currentHost;
    private File file ;
    private int x;
    private int y;
    private int programCounter ;
    
    public Robot(Host currentHost, int x, int y, File file) {
        this.registers = new ArrayList<>();
        this.registers.add(new Register(0,"T"));
        this.registers.add(new Register(0,"X"));
        this.registers.add(new Register(file,"F"));
        this.currentHost = currentHost;
        this.x = x;
        this.y = y;
        this.programCounter = 0;
    }

    public Host getCurrentHost() {
        return currentHost;
    }

    public void setCurrentHost(Host currentHost) {
        this.currentHost = currentHost;
    }

    public int getFile() {
        return file.getId();
    }

    public void setFile(int file) {
        this.file = new File(file);
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }



    public void addi(Register registerA, Register registerB, Register destRegister) {
        int valueA = getRegisterValue(registerA);
        int valueB = getRegisterValue(registerB);
        int result = Math.max(Math.min(valueA + valueB,9999), -9999);
        setRegisterValue(destRegister.getName(), result);
    }

    public void muli(Register registerA, Register registerB, Register destRegister) {
        int valueA = getRegisterValue(registerA);
        int valueB = getRegisterValue(registerB);
        int result = Math.max(Math.min(valueA * valueB, 9999), -9999);
        setRegisterValue(destRegister.getName(), result);
    }

    public void subi(Register registerA, Register registerB, Register destRegister) {
        int valueA = getRegisterValue(registerA);
        int valueB = getRegisterValue(registerB);
        int result = Math.max(Math.min(valueA - valueB, 9999), -9999);
        setRegisterValue(destRegister.getName(), result);
    }

    public void copy(Register sourceRegister, Register destRegister) {
        int value = getRegisterValue(sourceRegister);
        setRegisterValue(destRegister.getName(), value);
    }




    /* pas encore fini  */
    public void jump(int numLines) {
        int newProgramCounter = programCounter + numLines;
        if (newProgramCounter < 0 || newProgramCounter >= instructions.size()) {
            throw new IllegalArgumentException("Invalid jump target");
        }
        programCounter = newProgramCounter;
    }
    
    public void fjump(int numLines) {
        if (getRegister("T").getValue().equals("0")) {
            jump(numLines);
        }
    }
/**
     * Moves the robot to the specified port on the current host.
     *
     * @param port The port number to move to.
     * @requires port must be between 0 and 3 inclusive.
     * @throws IllegalArgumentException If the port is invalid.
     */
    public void moveToPort(int port) {
        if (port < 0 || port > 3) {
            throw new IllegalArgumentException("Invalid port number: ");
        }

        int newX = x;
        int newY = y;

        switch (port) {
            case 0:
                newX--;
                break;
            case 1:
                newY++;
                break;
            case 2:
                newX++;
                break;
            case 3:
                newY--;
                break;
            default:
                throw new IllegalArgumentException("Invalid port number: " );
        }

        if (isValidMove(newX, newY)) {
            x = newX;
            y = newY;
        } else {
            throw new IllegalArgumentException("Invalid port destination: out of bounds or occupied space");
        }
    }

    /**
     * Changes the robot's position based on the given port number.
     *
     * @param portNumber The port number to follow.
     * @requires portNumber must be a valid port number.
     * @throws IllegalArgumentException If the port number is not valid.
     */
    public void link(int portNumber) {
        moveToPort(portNumber);
    }

    private boolean isValidMove(int newX, int newY) {
        return newX >= 0 && newX < currentHost.getGridSize() && newY >= 0 && newY < currentHost.getGridSize() && currentHost.getMemoryGrid()[newX][newY] == 0;
    }


    public void executeInstruction(Instruction2 instruction) {

        /*les getters que j'ai fait ici dans le switch vont etre définis dans  la classe instructions de benoit */
        switch (instruction.getName()) {
            case "ADDI":
                addi(instruction.getRegisterA(), instruction.getRegisterB(), instruction.getDestRegister());
                break;
            case "MULI":
                muli(instruction.getRegisterA(), instruction.getRegisterB(), instruction.getDestRegister());
                break;
            case "SUBI":
                subi(instruction.getRegisterA(), instruction.getRegisterB(), instruction.getDestRegister());
                break;
            case "COPY":
                copy(instruction.getSourceRegister(), instruction.getDestRegister());
                break;
            case "JUMP":
                jump(instruction.getNumLines());
                break;
            case "FJUMP":
                fjmp(instruction.getNumLines());
                break;
            case "LINK":
                link(instruction.getLinkNumber());
                break;

            case "GRAB":
                grab(instruction.getFile());
            case "DROP":
                drop(instruction.getFile());
            case "TEST EOF":
                test_eof(instruction.getFile());
            case "DIVI":
                divi(instruction.getRegisterA(), instruction.getRegisterB(), instruction.getDestRegister());
                
            case "MODI":
                modi(instruction.getRegisterA(),instruction.getRegisterB(),instruction.getDestRegister());

            /*j'ai pas encore fait toutes les instructions demandés  */





                
            default:
                throw new IllegalArgumentException("This name of instruction is invalid ");
        }
    }
/**
     * Récupère la valeur d'un registre donné.
     *
     * @param register Le numéro du registre.
     * @return La valeur du registre.
     * @requires register doit être compris entre 0 et 2 inclus.
     * @throws IllegalArgumentException Si register n'est pas valide.
     */


     
    public Register getRegister(String name) {
        for (Register register : registers) {
            if (register.getName().equals(name)) {
                return register;
            }
        }
        throw new IllegalArgumentException("Invalid register name: " );
    }

    public void divi(Register registerA, Register registerB, Register destRegister) {
        int valueA = getRegisterValue(registerA);
        int valueB = getRegisterValue(registerB);
    
        if (valueB == 0) {
            throw new IllegalArgumentException("you can't devise by zero");
        }
    
        int result = Math.max(Math.min(valueA / valueB, 9999), -9999);
        setRegisterValue(destRegister.getName(), result);
    }




    public void modi(Register registerA,Register registerB,Register destRegister){
        int valueA = getRegisterValue(registerA);
        int valueB = getRegisterValue(registerB);
    
        if (valueB == 0) {
            throw new IllegalArgumentException("you can't devise by zero ");
        }
    
        int result = valueA % valueB;
        setRegisterValue(destRegister.getName(), result);
    }





    private int getRegisterValue(Register register) {
        Object value = register.getValue();
        if (value instanceof Integer) {
            return (Integer) value;
        } else if (value instanceof String) {
            throw new IllegalArgumentException("Invalid register value: " );
        } else {
            throw new IllegalArgumentException("Invalid register value type: " );
        }
    }



    private void setRegisterValue(String registerName, Object value) {
    Register register = getRegister(registerName);
    register.setValue(value);
    }
    /*each Exa can hold a file which can contain values numerical ones or Strings */

    private void grab(File file){

    this.setRegisterValue("F",file.getId());
    }
    /*if an Exa  dropes his file it means that the F regoister will point to null*/ 
    private void drop(File file){
    this.setRegisterValue("F",0);
    }

    public void test_eof(File file) {
        if (file.getValues().isEmpty()) {
            setRegisterValue("T", 1);
        } else {
            Iterator<Object> iterator = file.getValues().iterator();
            while (iterator.hasNext()) {
                iterator.next();
            }
            if (iterator.hasNext()) {
                setRegisterValue("T", 0);
            } else {
                setRegisterValue("T", 1);
            }
        }
    }




    public int getProgramCounter() {
        return programCounter;
    }

    public void setProgramCounter(int programCounter) {
        this.programCounter = programCounter;
    }

    


    
    @Override
    public Robot clone() {
        try {
            Robot clonedRobot = (Robot) super.clone();
            clonedRobot.registers = new ArrayList<>(registers);
            if (this.file != null) {
                clonedRobot.file = new File(this.file.getId());
            }
            return clonedRobot;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }



    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Robot)) {
            return false;
        }
        Robot other = (Robot) o;
        return Objects.equals(file, other.file)
                && registers.equals(other.registers)
                && programCounter == other.programCounter;
    }
}




