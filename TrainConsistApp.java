import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TrainConsistApp {

    // Key Requirement: Reusing the Bogie class (upgraded with a 'type' field for categorization)
    static class Bogie {
        private String type;
        private String name;
        private int capacity;

        public Bogie(String type, String name, int capacity) {
            this.type = type;
            this.name = name;
            this.capacity = capacity;
        }

        // Lambda Classification Logic will use this getter
        public String getType() { return type; }
        public String getName() { return name; }
        public int getCapacity() { return capacity; }

        @Override
        public String toString() {
            return "[ " + name + " | Capacity: " + capacity + " ]";
        }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 9: Grouping with Stream Collectors ---\n");
        
        // Setup: Create a list of mixed bogie types
        List<Bogie> trainConsist = new ArrayList<>();
        trainConsist.add(new Bogie("Passenger", "Sleeper", 72));
        trainConsist.add(new Bogie("Passenger", "AC Chair", 78));
        trainConsist.add(new Bogie("Freight", "Coal Wagon", 100));
        trainConsist.add(new Bogie("Freight", "Oil Tanker", 50));
        trainConsist.add(new Bogie("Passenger", "First Class", 24));
        
        // Key Concepts: stream(), groupingBy(), and Map Output Structure
        // This pipeline streams the list and automatically sorts them into a Map.
        // The Key is the 'type' (String), and the Value is a List of Bogies belonging to that type.
        Map<String, List<Bogie>> groupedBogies = trainConsist.stream()
                .collect(Collectors.groupingBy(bogie -> bogie.getType()));
        
        // Key Requirement: Print the grouped bogie structure
        System.out.println("--- Grouped Train Consist Report ---");
        for (Map.Entry<String, List<Bogie>> category : groupedBogies.entrySet()) {
            System.out.println("\nCategory: " + category.getKey().toUpperCase());
            
            // Iterate through the list of bogies inside this specific category
            for (Bogie bogie : category.getValue()) {
                System.out.println("   -> " + bogie);
            }
        }
    }
}