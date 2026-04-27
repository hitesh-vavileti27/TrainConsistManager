import java.util.Arrays;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 17: Library Sorting with Arrays.sort() ---\n");
        
        // Key Requirement: Create an array of bogie type names
        String[] bogieTypes = {"Sleeper", "Guard", "First Class", "Cargo", "AC Chair"};
        
        // Key Requirement: Print using Arrays.toString()
        System.out.println("--- Original Unsorted Bogies ---");
        System.out.println(Arrays.toString(bogieTypes));
        
        // Key Requirement & Concept: Use Arrays.sort() for Natural Ordering
        // No manual swap logic is needed. Java handles the complexities internally.
        Arrays.sort(bogieTypes);
        
        System.out.println("\n--- Sorted Bogies (Alphabetical Order) ---");
        System.out.println(Arrays.toString(bogieTypes));
    }
}