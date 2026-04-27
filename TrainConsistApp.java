import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainConsistApp {

    // Key Requirement: Reusing the Bogie class from UC7
    static class Bogie {
        private String name;
        private int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public String getName() { return name; }
        public int getCapacity() { return capacity; }

        @Override
        public String toString() {
            return "[ " + name + " | Seats: " + capacity + " ]";
        }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 8: Filtering with Stream API ---\n");
        
        // Setup: Reusing the Bogie list creation
        List<Bogie> passengerBogies = new ArrayList<>();
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 78));
        passengerBogies.add(new Bogie("First Class", 24));
        
        System.out.println("--- All Available Bogies ---");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
        
        // Key Concepts: Stream API, filter(), Lambda Expressions, and collect()
        // We create a stream, apply our condition (capacity > 60), and package the results into a new list.
        List<Bogie> highCapacityBogies = passengerBogies.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList()); // Note: In Java 16+, you can just use .toList()
        
        // Key Requirement: Display the filtered bogies
        System.out.println("\n--- Filtered Bogies (Capacity > 60) ---");
        for (Bogie bogie : highCapacityBogies) {
            System.out.println(bogie);
        }
    }
}