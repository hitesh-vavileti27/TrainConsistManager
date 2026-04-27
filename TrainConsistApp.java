import java.util.HashSet;
import java.util.Set;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 3: Preventing Duplicate Bogie IDs ---\n");
        
        // Key Requirement & Concept: Set Interface and HashSet
        // A Set is used instead of a List because we cannot allow two bogies to share the same ID.
        Set<String> bogieIds = new HashSet<>();
        
        // Key Requirement: Add bogie IDs
        System.out.println("Registering Bogie IDs...");
        bogieIds.add("B101");
        bogieIds.add("B102");
        bogieIds.add("B103");
        
        // Key Concept: Automatic Deduplication
        System.out.println("Attempting to register duplicate ID 'B102'...");
        // The add() method returns false if the element already exists in the Set
        boolean isAdded = bogieIds.add("B102"); 
        
        System.out.println("Was duplicate 'B102' added? " + isAdded + "\n");
        
        // Key Requirement & Concept: Display Unique IDs and Unordered Storage
        // Notice in the output that HashSets do not guarantee insertion order!
        System.out.println("Final Unique Bogie IDs Registered:");
        for (String id : bogieIds) {
            System.out.println("- " + id);
        }
        
        System.out.println("\nTotal unique bogies registered: " + bogieIds.size());
    }
}