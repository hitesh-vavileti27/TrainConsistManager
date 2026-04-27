import java.util.ArrayList;
import java.util.List;

// Key Concept: Class - Container for the program data and logic
public class TrainConsistApp {

    // Key Concept: Main Method & Static Keyword - The entry point of the Java application
    public static void main(String[] args) {
        
        // Key Concept: Console Output - Printing the welcome message
        System.out.println("=== Train Consist Management App ===");
        
        // Key Concept: List Interface, ArrayList, & Dynamic Initialization
        // We create an empty collection that can grow dynamically as bogies are added.
        // (Using String here to represent bogie names/IDs, but this could be a custom Bogie object)
        List<String> trainConsist = new ArrayList<>();
        
        // Key Concept: Console Output - Displaying the initial state
        System.out.println("Train consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());
        
        // Program continues...
    }
}