public class JumpInstruction extends Instruction {
    private int numLinesToJump;

    public JumpInstruction(String name, int numLinesToJump, Robot robot) {
        super(name, robot);
        this.numLinesToJump = numLinesToJump;
    }

    public int getNumLines() {
        return numLinesToJump;
    }
    
}