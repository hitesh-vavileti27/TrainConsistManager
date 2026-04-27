import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 2: Dynamic Insertion and Removal ---\n");
        
        // Key Requirement: Create an ArrayList<String> for passenger bogies
        // Key Concept: ArrayList (Resizable collection)
        List<String> passengerBogies = new ArrayList<>();
        
        // Key Requirement & Concept: Add bogies using add() method
        // Notice how it preserves insertion order
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");
        
        // Key Requirement: Print the list after insertion
        System.out.println("Initial Bogies Attached:");
        System.out.println(passengerBogies);
        System.out.println("Total count: " + passengerBogies.size() + "\n");
        
        // Key Requirement & Concept: Remove one bogie using remove() method
        System.out.println("Detaching 'AC Chair'...");
        passengerBogies.remove("AC Chair");
        
        // Key Requirement & Concept: Use contains() to check if 'Sleeper' exists
        boolean hasSleeper = passengerBogies.contains("Sleeper");
        System.out.println("Checking consist... Is 'Sleeper' still attached? " + hasSleeper + "\n");
        
        // Key Requirement: Print final list state
        System.out.println("Final Train Consist State:");
        System.out.println(passengerBogies);
        System.out.println("Final count: " + passengerBogies.size());
    }
}