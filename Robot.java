import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * Un robot est une entité qui peut executer des instructions.
 */
public class Robot extends Entity implements Cloneable {
    private List<Register> registers;  
    private ArrayList<Instruction> instructions; 
    private File file ;
    private Point coordonnees;
    private Piece currentPiece;
    private int programCounter; //sert d'index pour le parcours de la liste des instruction du robot
    private String name;
    private boolean vivant;
    

    /**
     * Constructeur de la classe Robot.
     * Initialise un robot avec un nom, une piece courante, des coordonnées et un fichier.
     * @param name Le nom du robot.
     * @param currentPiece La pièce courante du robot.
     * @param coordonnees Les coordonnées du robot.
     * @param file Le fichier tenu par le robot.
     */
    public Robot(String name, Piece currentPiece, Point coordonnees, File file) {
        this.registers = new ArrayList<>();
        this.registers.add(new Register(0,"T"));
        this.registers.add(new Register(0,"X"));
        this.registers.add(new Register(file.getId(),"F"));
        this.name = name;
        this.currentPiece = currentPiece;
        this.coordonnees = coordonnees;
        currentPiece.ajouterEntity(this, coordonnees);
        this.programCounter = 0; //on commence toujours par la première instruction c-a-d celle a l'index 0
        this.file = file;
        this.instructions = new ArrayList<>();
        this.vivant = true;
    }

    /**
     * Constructeur de la classe Robot.
     * Initialise un robot avec un nom, une piece courante et des coordonnées.
     * @param name Le nom du robot.
     * @param currentPiece La pièce courante du robot.
     * @param coordonnees Les coordonnées du robot.
     */
    public Robot(String name, Piece currentPiece, Point coordonnees) {
        this.registers = new ArrayList<>();
        this.registers.add(new Register(0,"T"));
        this.registers.add(new Register(0,"X"));
        this.registers.add(new Register(0,"F"));
        this.name = name;
        this.currentPiece = currentPiece;
        this.coordonnees = coordonnees;
        currentPiece.ajouterEntity(this, coordonnees);
        this.programCounter = 0; //idem
        this.file = null;
        this.instructions = new ArrayList<>();
        this.vivant = true;
    }

    /**
     * 
     * @return listes des instruction du robot
     */
    public ArrayList<Instruction> getInstructions(){
        return this.instructions;
    }

    /**
     * Ajoute l'instruction spécifiée à la fin de la liste des instructions du robot
     * @param i Instruction à ajouter
     */
    public void addInstruction(Instruction i){
        instructions.add(i);
    }

    /**
     * Retire la première itération de l'instruction spécifiée dans la liste des instructions du robot
     * @param i Instruction à retirer
     * @return Vrai si on a reussi à retirer l'instruction 
     */
    public boolean removeInstruction(Instruction i){
        return this.instructions.remove(i);
    }

    /**
     * 
     * @return La pièce dans laquelle se trouve le robot actuellement
     */
    public Piece getCurrentPiece(){
        return currentPiece;
    }

    /**
     * Deplace le robot dans la pièce souhaitée (il gardera les même coordonnées)
     * @param piece Piece dans laquelle deplacer le robot
     * @return Vrai si succès
     */

    /**
     * Deplace le robot dans la pièce souhaitée (il gardera les même coordonnées)
     * @param piece Piece dans laquelle deplacer le robot
     * @return Vrai si succès
     */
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

    /**
     *
     * @return Les coordonnées du robot
     */
    public String getName(){
        return name;
    }

    /**
     * 
     * @return Le fichier tenu par le robot
     */
    public File getFile() {
        return this.file;
    }

    /**
     *
     * @return Les coordonnées du robot
     */
    public boolean hasFile() {
        return file != null;
    }


    /**
     *
     * @return Les coordonnées du robot
     */
    public void setFile(File file) {
        if(!hasFile()){
            this.getRegister("F").setValue(0);
        }
        this.file = file;
        this.getRegister("F").setValue((Integer) file.getId());
    }


    /**
     *
     * @return Defini la coordonnée x du robot
     */
    public void setX(int x) {
        this.coordonnees.x = x;
    }


    /**
     *
     * @return Defini la coordonnée y du robot
     */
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
        int valueA=0, valueB=0;

        if(source1 instanceof Register){
            Register a = (Register) source1;
            if (a.getName().equals("F")) {
                valueA = (Integer) file.getValue();
            } else {
                valueA = a.getValue();
            }
        } else {
            int num = (Integer) source1;
            valueA = num;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            if (b.getName().equals("F")) {
                valueB = (Integer) file.getValue();
            } else {
                valueB = b.getValue();
            }
            valueB = b.getValue();
        } else {
            int num = (Integer) source2;
            valueB = num;
        }

        int res = Math.max(Math.min(valueA + valueB,9999), -9999);
        if (dest.getName().equals("F")) {
            file.add(res);
        } else {
            dest.setValue(res);
        }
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
            if (a.getName().equals("F")) {
                valueA = (Integer) file.getValue();
            } else {
                valueA = a.getValue();
            }
        } else {
            int num = (Integer) source1;
            valueA = num;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            if (b.getName().equals("F")) {
                valueB = (Integer) file.getValue();
            } else {
                valueB = b.getValue();
            }
            valueB = b.getValue();
        } else {
            int num = (Integer) source2;
            valueB = num;
        }

        int res = Math.max(Math.min(valueA * valueB,9999), -9999);
        if (dest.getName().equals("F")) {
            file.add(res);
        } else {
            dest.setValue(res);
        }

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
            if (a.getName().equals("F")) {
                valueA = (Integer) file.getValue();
            } else {
                valueA = a.getValue();
            }
        } else {
            int num = (Integer) source1;
            valueA = num;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            if (b.getName().equals("F")) {
                valueB = (Integer) file.getValue();
            } else {
                valueB = b.getValue();
            }
            valueB = b.getValue();
        } else {
            int num = (Integer) source2;
            valueB = num;
        }

        int res = Math.max(Math.min(valueA - valueB,9999), -9999);
        if (dest.getName().equals("F")) {
            file.add(res);
        } else {
            dest.setValue(res);
        }

    }

    /**
     * Prends deux Register et/ou Int comme sources ainsi qu'un Register comme destination
     * divise la valeur de la source1 par la source2 inscrit le resultat dans la valeur du registre de destination
     * 
     * @param source1 De type Register ou int seulement, la première source
     * @param source2 De type Register ou int seulement, la seconde source
     * @param dest De type Register, la destination
     */
    public void divi(Object source1, Object source2, Register dest){
        int valueA, valueB;

        if(source1 instanceof Register){
            Register a = (Register) source1;
            if (a.getName().equals("F")) {
                valueA = (Integer) file.getValue();
            } else {
                valueA = a.getValue();
            }
        } else {
            int num = (Integer) source1;
            valueA = num;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            if (b.getName().equals("F")) {
                valueB = (Integer) file.getValue();
            } else {
                valueB = b.getValue();
            }
            valueB = b.getValue();
        } else {
            int num = (Integer) source2;
            valueB = num;
        }

        int res = Math.max(Math.min(valueA / valueB,9999), -9999);
        if (dest.getName().equals("F")) {
            file.add(res);
        } else {
            dest.setValue(res);
        }

    }

    /**
     * Prends deux Register et/ou Int comme sources ainsi qu'un Register comme destination
     * divise (modulo) la valeur de la source1 par la source2 inscrit le reste dans la valeur du registre de destination
     * 
     * @param source1 De type Register ou int seulement, la première source
     * @param source2 De type Register ou int seulement, la seconde source
     * @param dest De type Register, la destination
     */
    public void modi(Object source1, Object source2, Register dest){
        int valueA, valueB;

        if(source1 instanceof Register){
            Register a = (Register) source1;
            if (a.getName().equals("F")) {
                valueA = (Integer) file.getValue();
            } else {
                valueA = a.getValue();
            }
        } else {
            int num = (Integer) source1;
            valueA = num;
        }

        if(source2 instanceof Register){
            Register b = (Register) source2;
            if (b.getName().equals("F")) {
                valueB = (Integer) file.getValue();
            } else {
                valueB = b.getValue();
            }
            valueB = b.getValue();
        } else {
            int num = (Integer) source2;
            valueB = num;
        }

        int res = Math.max(Math.min(valueA % valueB,9999), -9999);
        if (dest.getName().equals("F")) {
            file.add(res);
        } else {
            dest.setValue(res);
        }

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
            if (a.getName().equals("F")) {
                value = (Integer) file.getValue();
            } else {
                value = a.getValue();
            }
        } else {
            int num = (Integer) source;
            value = num;
        }
        if (dest instanceof Register) {
            Register b = (Register) dest;
            if (b.getName().equals("F")) {
                file.add(value);
            } else {
                b.setValue(value);
            }
        }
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
                    if(destination != null){
                        if(!(setCurrentPiece(destination))){
                            throw new IllegalStateException("Impossible de deplacer le robot dans la piece pointée par la porte (pas de place ?)");
                        } else {
                            /*int temp = porte.getlinkNumber();
                            porte.setLinkNumber(porte.getOldLinkNumber());
                            porte.setOldLinkNumber(temp);
                            return;*/
                            return;
                        }

                    } else {
                        throw new IllegalStateException("la pièce n'existe pas");
                    }
                }
            }
        }
        System.out.println("Aucune porte accessible avec le numéro spécifié");
    }


    /**
     * 
     * @return La prochaine instruction qui sera executée par executePas()
     */
    public Instruction getNextInstruction(){
        return instructions.get(programCounter);
    }

    /**
     * 
     * @return Vrai si le robot à executé toutes ses instructions
     */
    public boolean aFini(){
        return (programCounter == getInstructions().size() && this.vivant);
    }

    /**
     * Execute la prochaine instruction (cad )
     */
    public void executePas(){
        if(programCounter >= 0 && programCounter < getInstructions().size()){
            executeInstruction(instructions.get(programCounter));
            programCounter++;
        } else {
            System.out.println("Plus aucune instruction à executer");
        }
    }


    /**
     * Execute l'instruction spécifiée
     * @param instruction L'instruction à executer
     */
    public <T extends Instruction> void executeInstruction(T instruction) {

        /*les getters que j'ai fait ici dans le switch vont etre définis dans  la classe instructions de benoit */
        
        switch (instruction.getName()) {
            case "ADDI":
                addi(instruction.getArgumentA(), instruction.getArgumentB(), instruction.getDestRegister());
                break;
            case "MULI":
                muli(instruction.getArgumentA(), instruction.getArgumentB(), instruction.getDestRegister());
                break;
            case "SUBI":
                subi(instruction.getArgumentA(), instruction.getArgumentB(), instruction.getDestRegister());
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
            case "KILL":
                kill();
                break;
                //fin arthur
            case "DIVI":
                divi(instruction.getArgumentA(), instruction.getArgumentB(), instruction.getDestRegister());
                break;  

            //Meta-fichiers
            case "MAKELIFO":
                makelifo();
                break;
            case "MAKEFIFO":
                makefifo();
                break;
            case "MAKE":
                make();
                break;
            case "TESTEOF":
                test_eof(this.getFile());
                break;
            case "VOIDF":
                voidf();
                break;
            case "GRAB":
                grab(instruction.getFile());
                break;
            case "DROP":
                drop();
                break;
            case "SEEK":
                seek(instruction.getArgumentA());
                break;
            case "WIPE":
                wipe();
                break;
                
            case "MODI":
                modi(instruction.getArgumentA(),instruction.getArgumentB(),instruction.getDestRegister());
                break;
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

    /**
     *
     * @return La liste des registres du robot
     */
    public List<Register> getRegisters(){
        return registers;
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

    /**
     * Modifie la valeur d'un registre donné.
     *
     * @param register Le numéro du registre.
     * @param value La nouvelle valeur du registre.
     *
     * @throws IllegalArgumentException Si register n'est pas valide.
     */
    private void setRegisterValue(String registerName, int value) {
        Register register = getRegister(registerName);
        register.setValue(value);
    }

   /**
     * Prends un fichier et le met dans le robot
     *
     * @param file Le fichier à prendre
     */
    private void grab(File file){
        if (hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas prendre un fichier s'il en tient déjà un");
        } else {
            if(this.getCurrentPiece().getListFilesDansPiece().contains(file)){ //le robot ne peut grab un fichier que s'il est dans la même piece que le robot
                this.getCurrentPiece().retirerEntity(file);
                this.setFile(file);
            } else {
                System.out.println("fichier n'est pas/plus dans la piece");
            }
        }
    }
 
    /**
     * Dépose le fichier que le robot tient
     */
    private void drop(){
        if (!hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas déposer un fichier s'il n'en tient pas un");
        } else {
            this.getCurrentPiece().ajouterEntity(this.getFile(), new Point(0, 0));
            this.file = null;
            this.setRegisterValue("F",0);
        }
    }

    /**
     *
     * Créer un fichier de type LIFO
     */
    public void makelifo(){
        if (hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas créer un fichier s'il en tient déjà un");
        }
        int id = (int) (Math.random() * 1000);
        Stack stack = new Stack(id);
        this.setFile(stack);
    }

    /**
     *
     * Créer un fichier de type FIFO
     */
    public void makefifo(){
        if (hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas créer un fichier s'il en tient déjà un");
        }
        int id = (int) (Math.random() * 1000);
        Queue fifo = new Queue(id);
        this.setFile(fifo);
    }
    
    /**
     *
     * Créer un fichier normal
     */
    public void make(){
        if (hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas créer un fichier s'il en tient déjà un");
        }
        int id = (int) (Math.random() * 1000);
        File file = new File(id);
        this.setFile(file);
    }

    /**
     *
     * Efface le fichier que le robot tient
     */
    public void wipe(){
        if (!hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas effacer un fichier s'il n'en tient pas un");
        }
        this.file = null;
        this.getRegister("F").setValue(0);
    }

    /**
     *
     * Cherche dans le fichier que le robot tient
     * @param arg Le nombre de lignes à chercher
     */
    public void seek(Object arg){
        if (!hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas chercher dans un fichier s'il n'en tient pas un");
        }
        int i = (Integer) arg;
        switch (file.getType()) {
            case "Pile":
            case "File":
                break;
            default:
                file.setPointer(file.getPointeur() + i);
                break;
        }
    }
    
    /**
     *
     * Teste si le fichier que le robot tient est vide
     * @param file Le fichier à tester
     */
    public void test_eof(File file) {
        if (!hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas tester la fin d'un fichier s'il n'en tient pas un");
        }
        switch (file.getType()) {
            case "Pile":
            case "File":
                if (file.isEmpty()){
                    this.getRegister("T").setValue(1);
                } else {
                    this.getRegister("T").setValue(0);
                }
                break;
            default:
                if (file.getPointeur() == file.getSize() - 1){
                    this.getRegister("T").setValue(1);
                } else {
                    this.getRegister("T").setValue(0);
                }
                break;
        }
    }

    /**
     *
     * Vide le fichier que le robot tient
     */
    public void voidf(){
        if (!hasFile()) {
            throw new IllegalStateException("Le robot ne peut pas vider un fichier s'il n'en tient pas un");
        }
        file.remove();
    }
    /**
     *
     * Tente de tuer le robot
     */
    public void kill(){
        if(this.getFile() != null && this.getRegister("F").getValue() != 0){
         drop();
    }
        this.getCurrentPiece().retirerEntity(this);
        this.getInstructions().clear();
        this.programCounter = 0;
        changeVivant(false);   
    }
    
    /**
     *
     * @return Vrai si le robot est vivant
     */
    public boolean estVivant(){
        return this.vivant;
    }

    /**
     *
     * @param b Le nouveau statut du robot
     */
    public void changeVivant(boolean b){
        this.vivant = b;
    }

    /**
     *
     * @return Le programCounter du robot
     */
    public int getProgramCounter() {
        return programCounter;
    }

    /**
     *
     * @param programCounter La nouvelle valeur du programCounter
     */
    public void setProgramCounter(int programCounter) {
        this.programCounter = programCounter;
    }
    
    /**
     *
     * @return Un clone du robot
     */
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

    /**
     *
     * @return true si les deux robots sont égaux, faux sinon
     */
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

    /**
     *
     * @return La représentation du robot (affichage terminal)
     */
    char getRepresentation() {
        return 'R';
    }
}