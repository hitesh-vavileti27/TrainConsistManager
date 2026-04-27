import java.util.HashMap;
import java.util.Map;

public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 6: Bogie Capacity Mapping with HashMap ---\n");
        
        // Key Requirement & Concept: Create a HashMap<String, Integer>
        // The Map interface defines the contract for key-value pairs.
        // String represents the Bogie Type (Key), Integer represents the Capacity (Value).
        Map<String, Integer> bogieCapacities = new HashMap<>();
        
        // Key Requirement & Concept: Insert capacities using the put() method
        System.out.println("Registering bogie seating and load capacities...");
        bogieCapacities.put("Sleeper", 72);
        bogieCapacities.put("AC Chair", 78);
        bogieCapacities.put("First Class", 24);
        
        // Key Concept: Fast Lookup Using Keys
        // HashMaps allow instant retrieval of a value if you know the key.
        System.out.println("\n--- Quick Lookup ---");
        System.out.println("Retrieving capacity for 'Sleeper': " + bogieCapacities.get("Sleeper") + " passengers\n");
        
        // Key Requirement & Concept: Iterate over the map using entrySet()
        // entrySet() gives us a set of Map.Entry objects, containing both the key and the value.
        System.out.println("--- Complete Capacity Report ---");
        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            System.out.println("Bogie Type: [ " + entry.getKey() + " ] --> Capacity: " + entry.getValue());
        }
    }
}