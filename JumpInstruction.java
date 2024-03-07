public class JumpInstruction extends Instruction {
    private int numLinesToJump;

    public JumpInstruction(String name, int numLinesToJump, Robot robot) {
        super(name, robot);
        this.numLinesToJump = numLinesToJump;
    }

    /**
     * 
     * @return nombres d'instructions à sauter dans le 'pas' d'instructoion
     */
    public int getNumLines() {
        return numLinesToJump;
    }
    
}