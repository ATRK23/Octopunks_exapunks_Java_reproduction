import java.util.ArrayList;
import java.util.Arrays;

public class AssembleurParser {
    private String code;
    public AssembleurParser(String code){
        this.code = code;
    }
    public ArrayList<Instruction> parseInput() {
        ArrayList<Instruction> instructions = new ArrayList<>();    
        String[] lines = code.split("\n");    
        
        for (String line : lines) {            
            String[] parts = line.trim().split("\\s+");

            String name = parts[0]; // Le premier élément est le nom de l'instruction
            // si le nom de l'opérateur entrée par l'utilisateur n'est pas bon
            if (!isValidOperator(name)){
                throw new IllegalArgumentException("Opérateur invalide :" + name);
            }

            String[] arguments = Arrays.copyOfRange(parts, 1, parts.length); // Le reste sont les arguments
            ArrayList<Register> liste_arg = new ArrayList<>();
            for (String arg : arguments){
                liste_arg.add(new Register(null,arg));
            }            
            Instruction instruction = new Instruction(name, liste_arg);
            instructions.add(instruction);
        }
        
        return instructions;
    }
    private boolean isValidOperator(String operator) {
        return operator.equals("ADDI") || operator.equals("SUBI") || operator.equals("MULI") ||
               operator.equals("DIVI") || operator.equals("MODI") || operator.equals("COPY") ||
               operator.equals("LINK");
    }
}