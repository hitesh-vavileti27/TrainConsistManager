import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 5: Ordered Uniqueness with LinkedHashSet ---\n");
        
        // Key Requirement & Concept: Create a LinkedHashSet
        // Combines the uniqueness of a Set with the ordering of a LinkedList
        Set<String> trainFormation = new LinkedHashSet<>();
        
        // Key Requirement & Concept: Attach bogies (Insertion Order Preservation)
        System.out.println("Attaching bogies to the formation...");
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");
        
        System.out.println("Current Formation: " + trainFormation + "\n");
        
        // Key Requirement & Concept: Attempt to attach a duplicate bogie
        System.out.println("Attempting to attach another 'Sleeper' bogie...");
        boolean isAdded = trainFormation.add("Sleeper");
        
        // Key Concept: Automatic Deduplication
        System.out.println("Was duplicate 'Sleeper' attached? " + isAdded + "\n");
        
        // Key Requirement & Concept: Display the final formation order (Ordered Iteration)
        System.out.println("Final Train Formation (Order Maintained, No Duplicates):");
        int position = 1;
        for (String bogie : trainFormation) {
            System.out.println("Position " + position + ": [ " + bogie + " ]");
            position++;
        }
    }
}