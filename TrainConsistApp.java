import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 11: Format Validation with Regex ---\n");
        
        // Key Requirement & Concept: Define regex patterns
        // "TRN-\\d{4}" means exactly the letters 'TRN-' followed by exactly 4 digits.
        // "PET-[A-Z]{2}" means exactly the letters 'PET-' followed by exactly 2 uppercase letters.
        String trainIdRegex = "TRN-\\d{4}";
        String cargoCodeRegex = "PET-[A-Z]{2}";
        
        // Key Requirement & Concept: Compile patterns using the Pattern class
        // Compiling the pattern once makes it highly efficient to reuse against multiple inputs.
        Pattern trainPattern = Pattern.compile(trainIdRegex);
        Pattern cargoPattern = Pattern.compile(cargoCodeRegex);
        
        // Test inputs representing what a User might enter
        String[] sampleTrainIds = {"TRN-1234", "TRN-89A", "TRN-98765"};
        String[] sampleCargoCodes = {"PET-XY", "PET-12", "pet-AB"};
        
        // Key Requirement: Validate Train IDs
        System.out.println("--- Train ID Validation ---");
        for (String id : sampleTrainIds) {
            // Key Concept: Create Matcher objects and use matches()
            Matcher matcher = trainPattern.matcher(id);
            if (matcher.matches()) {
                System.out.println("[ACCEPTED] " + id + " is a valid Train ID.");
            } else {
                System.out.println("[REJECTED] " + id + " is invalid. Format must be TRN-XXXX (4 digits).");
            }
        }
        
        // Key Requirement: Validate Cargo Codes
        System.out.println("\n--- Cargo Code Validation ---");
        for (String code : sampleCargoCodes) {
            Matcher matcher = cargoPattern.matcher(code);
            if (matcher.matches()) {
                System.out.println("[ACCEPTED] " + code + " is a valid Cargo Code.");
            } else {
                System.out.println("[REJECTED] " + code + " is invalid. Format must be PET-XX (2 uppercase letters).");
            }
        }
    }
}