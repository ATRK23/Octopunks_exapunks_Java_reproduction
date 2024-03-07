import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;


public class Robot extends Entity implements Cloneable {
    private List<Register> registers;  
    private List<Instruction> instructions; 
    private int[][] memoryGrid;
    private File file ;
    private Point coordonnees;
    private Piece currentPiece;
    private int programCounter ;
    private String name;
    
    public Robot(/*int[][] memoryGrid, */String name, Piece currentPiece, Point coordonnees, File file) {
        this.registers = new ArrayList<>();
        this.registers.add(new Register(0,"T"));
        this.registers.add(new Register(0,"X"));
        this.registers.add(new Register(file,"F"));
        this.name = name;
        //this.memoryGrid = memoryGrid;
        this.currentPiece=currentPiece;
        this.coordonnees = coordonnees;
        currentPiece.ajouterEntity(this, coordonnees);
        this.programCounter = 0;
    }

    /*public int[][] getMemoryGrid() {
        return memoryGrid;
    }

    public void setMemoryGrid(int[][] memoryGrid) {
        this.memoryGrid = memoryGrid;
    }*/

    public Piece getCurrentPiece(){
        return currentPiece;
    }

    public boolean setCurrentPiece(Piece piece){
        if(currentPiece.equals(piece)) return true;
        /*if(piece.ajouterEntity(this, coordonnees)){
            currentPiece.retirerEntity(this);
            currentPiece=piece;
            return true;
        }*/
        Point destCoord = piece.chercherDeLaPlace();
        if(destCoord != null){
            if(currentPiece.retirerEntity(this)){
                if(piece.ajouterEntity(this, destCoord)){
                    currentPiece=piece;
                return true;
                }
            }
        }
        return false;
    }


    public String getName(){
        return name;
    }

    public File getFile() {
        return file;
    }

    public void setFile(int file) {
        this.file = new File(file);
    }

    public void setX(int x) {
        this.coordonnees.x = x;
    }

    public void setY(int y) {
        this.coordonnees.y = y;
    }

    /**
     * Prends deux Register et/ou Int comme sources ainsi qu'un Register comme destination
     * Additionne les valeurs des deux sources et l'inscrit dans la valeur de la destination
     * 
     * @param source1 De type Register ou int seulement, la première source
     * @param source2 De type Register ou int seulement, la seconde source
     * @param dest De type Register, la destination
     */
    public void addi(Object source1, Object source2, Register dest){
        int valueA, valueB;

        if(source1 instanceof Register){
            Register a = (Register) source1;
            valueA = a.getValue();
        } else {
            int a = (int) source1;
            valueA = a;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            valueB = b.getValue();
        } else {
            int b = (int) source2;
            valueB = b;
        }

        int res = Math.max(Math.min(valueA + valueB,9999), -9999);
        dest.setValue(res);

    }


    /**
     * Prends deux Register et/ou Int comme sources ainsi qu'un Register comme destination
     * Multiplie les valeurs des deux sources et l'inscrit dans la valeur de la destination
     * 
     * @param source1 De type Register ou int seulement, la première source
     * @param source2 De type Register ou int seulement, la seconde source
     * @param dest De type Register, la destination
     */
    public void muli(Object source1, Object source2, Register dest){
        int valueA, valueB;

        if(source1 instanceof Register){
            Register a = (Register) source1;
            valueA = a.getValue();
        } else {
            int a = (int) source1;
            valueA = a;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            valueB = b.getValue();
        } else {
            int b = (int) source2;
            valueB = b;
        }

        int res = Math.max(Math.min(valueA * valueB,9999), -9999);
        dest.setValue(res);

    }

/**
     * Prends deux Register et/ou Int comme sources ainsi qu'un Register comme destination
     * Soustrait les valeurs des deux sources et l'inscrit dans la valeur de la destination
     * 
     * @param source1 De type Register ou int seulement, la première source
     * @param source2 De type Register ou int seulement, la seconde source
     * @param dest De type Register, la destination
     */
    public void subi(Object source1, Object source2, Register dest){
        int valueA, valueB;

        if(source1 instanceof Register){
            Register a = (Register) source1;
            valueA = a.getValue();
        } else {
            int a = (int) source1;
            valueA = a;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            valueB = b.getValue();
        } else {
            int b = (int) source2;
            valueB = b;
        }

        int res = Math.max(Math.min(valueA - valueB,9999), -9999);
        dest.setValue(res);

    }

    /**
     * Copie la valeur de source dans la valeur de dest
     * @param source Valeur source de type Register ou Int
     * @param dest  Register avec la valeur à modifier
     */
    public void copy(Object source, Register dest){
        int value;

        if(source instanceof Register){
            Register a = (Register) source;
            value = a.getValue();
        } else {
            int a = (int) source;
            value = a;
        }

        dest.setValue(value);

    }




    /* pas encore fini  */
    public void jump(int numLines) {
        int newProgramCounter = programCounter + numLines;
        if (newProgramCounter < 0 || newProgramCounter >= instructions.size()) {
            throw new IllegalArgumentException("Invalid jump target");
        }
        programCounter = newProgramCounter;
    }
    
    // public void fjump(int numLines) {
    //     if (getRegister("T").getValue().equals("0")) {
    //         jump(numLines);
    //     }
    // }


    /**
     * Fait passer le robot par la porte spécifiée
     * 
     * @param linkNumber numéro identifiant de la porte par laquelle on veut passer
     */
    public void link(int linkNumber){
        Piece currentPiece = getCurrentPiece();

        for (Entity e : currentPiece.getEntities()){
            if(e instanceof Porte) {
                Porte porte = (Porte) e;

                if(porte.getlinkNumber() == linkNumber){

                    Piece destination = porte.getPieceDestination(currentPiece);
                    if(destination!=null){
                        if(!(setCurrentPiece(destination))){
                            throw new IllegalStateException("Impossible de deplacer le robot dans la piece pointée par la porte (pas de place ?)");
                        } else {
                            int temp = porte.getlinkNumber();
                            porte.setLinkNumber(porte.getOldLinkNumber());
                            porte.setOldLinkNumber(temp);
                            return;
                        }

                    } else {
                        throw new IllegalStateException("la pièce n'existe pas");
                    }
                }
            }
        }
        throw new IllegalArgumentException("Aucune porte accessible avec le numéro spécifié");
    }


    public <T extends Instruction> void executeInstruction(T instruction) {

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

                 //arthur
            case "JUMP":
                if (instruction instanceof JumpInstruction){
                    jump(((JumpInstruction) instruction).getNumLines());
                } else {
                    //erreur, getNumLines appartient à JumpInstruction, une sous-classe de Instruction.
                    throw new IllegalArgumentException("Instruction JUMP doit etre de type JumpInstruction");
                }
                break;
            case "FJUMP":
                if (instruction instanceof JumpInstruction){
                    jump(((JumpInstruction) instruction).getNumLines());
                } else {
                    //erreur, getNumLines appartient à JumpInstruction, une sous-classe de Instruction.
                    throw new IllegalArgumentException("Instruction FJUMP doit etre de type JumpInstruction");
                }
                break;
            case "LINK":
                link(instruction.getLinkNumber());
                break;
            case "GRAB":
                grab(getFile());
            case "DROP":
                drop(getFile());
            case "TEST EOF":
                test_eof(getFile());
                    //fin arthur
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

    public List<Register> getRegisters(){
        return registers;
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



    private void setRegisterValue(String registerName, int value) {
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

    
    public int getProgramSize() {
        return memoryGrid.length;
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

    char getRepresentation() { //affichage terminal
        return 'R';
    }
}






