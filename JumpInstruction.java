public class JumpInstruction extends Instruction {
    private int numLinesToJump;

    public JumpInstruction(String name, int numLinesToJump) {
        super(name);
        this.numLinesToJump = numLinesToJump;
    }

    public int getNumLines() {
        return numLinesToJump;
    }
    
}