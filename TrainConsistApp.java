import java.util.LinkedList;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 4: Chaining Bogies with LinkedList ---\n");
        
        // Key Requirement & Concept: Create a LinkedList for the consist.
        // We use the specific LinkedList class type here (instead of the List interface) 
        // to access special methods like addFirst() and removeLast().
        LinkedList<String> trainConsist = new LinkedList<>();
        
        // Key Requirement: Add bogies to build the initial train
        System.out.println("Assembling the initial train...");
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");
        
        System.out.println("Initial Consist: " + trainConsist + "\n");
        
        // Key Requirement & Concept: Insert a Pantry Car at position 2
        // In a zero-indexed list, index 2 means it will be inserted right after "Sleeper"
        System.out.println("Inserting 'Pantry Car' at position 2 (Index 2)...");
        trainConsist.add(2, "Pantry Car");
        
        System.out.println("Updated Consist: " + trainConsist + "\n");
        
        // Key Requirement & Concept: Remove the first and last bogie
        // Using Node Structure concepts, detaching the head and tail is highly efficient
        System.out.println("Detaching the first bogie (Engine) and last bogie (Guard)...");
        trainConsist.removeFirst();
        trainConsist.removeLast();
        
        // Key Requirement & Concept: Display the final ordered train consist
        // The LinkedList perfectly preserves the physical sequence of the remaining bogies.
        System.out.println("\nFinal Ordered Train Consist:");
        for (String bogie : trainConsist) {
            System.out.println(" [ " + bogie + " ] ");
        }
    }
}