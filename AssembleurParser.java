import java.util.ArrayList;

public class AssembleurParser {
    //private String code;
    public AssembleurParser(/*String code*/){
        //this.code = code;
    }

    public static Instruction parseLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Ligne d'entrée vide.");
        }
    
        // Diviser la ligne par les espaces blancs
        String[] parts = line.trim().split("\\s+");
    
        // Vérifier si des jetons ont été récupérés
        if (parts.length < 1) {
            throw new IllegalArgumentException("Opérateur manquant.");
        }
    
        String name = parts[0];
        if (!isValidOperator(name)) {
            throw new IllegalArgumentException("Opérateur invalide : " + name);
        }
    
        ArrayList<String> arguments = new ArrayList<>();
        for (int i = 1; i < parts.length; i++) {
            arguments.add(parts[i]);
        }
    
        return new Instruction(name, arguments);
    }

    private static boolean isValidOperator(String operator) {
        return operator.equals("ADDI") || operator.equals("SUBI") || operator.equals("MULI") ||
               operator.equals("DIVI") || operator.equals("MODI") || operator.equals("COPY") ||
               operator.equals("LINK");
    }
}