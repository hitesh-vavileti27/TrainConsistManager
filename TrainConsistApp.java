import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    // Helper method to encapsulate our search operation and defensive checks
    public static void searchBogie(List<String> trainConsist, String searchKey) {
        System.out.println("Initiating search for Bogie ID: [" + searchKey + "]...");

        // Key Requirement & Concept: State Validation & Fail-Fast Principle
        // We validate the condition *before* attempting any search logic.
        if (trainConsist == null || trainConsist.isEmpty()) {
            // Key Requirement: Throw IllegalStateException if no bogies exist
            throw new IllegalStateException("CRITICAL ERROR: Cannot perform search. The train consist is completely empty!");
        }

        // If the defensive check passes, normal search logic would execute here
        System.out.println(">>> Train state verified. Proceeding with search logic...");
        System.out.println(">>> [SUCCESS] Bogie search completed.");
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 20: Defensive Programming & State Validation ---\n");
        
        // Setup: We explicitly create an empty train consist
        List<String> emptyTrain = new ArrayList<>();
        
        System.out.println("Current Train Status: 0 Bogies Attached.\n");
        
        // Key Concept: Runtime Exception Handling
        try {
            // User triggers a search operation on the empty train
            searchBogie(emptyTrain, "B-404");
            
        } catch (IllegalStateException e) {
            // We catch the exception to gracefully display the error without crashing the whole app
            System.out.println(">>> [OPERATION HALTED] " + e.getMessage());
        }
        
        System.out.println("\n--- System Status ---");
        System.out.println("System remains online. Ready for new operations.");
    }
}