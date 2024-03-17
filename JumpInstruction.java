// Version: 1.0 non finalisé
public class JumpInstruction extends Instruction {
    private int numLinesToJump;

    public JumpInstruction(String name, int numLinesToJump, Robot robot) {
        super(name, robot);
        this.numLinesToJump = numLinesToJump;
    }

    /**
     * @return nombres d'instructions à sauter dans le 'pas' d'instruction
     */
    public int getNumLines() {
        return numLinesToJump;
    }
    
}