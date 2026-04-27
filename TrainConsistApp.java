import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    // Setup: Reusing the standard Bogie class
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
        System.out.println("--- Use Case 10: Aggregating Capacity with Stream Reduction ---\n");
        
        // Key Requirement: Reuse the list of Bogie objects
        List<Bogie> passengerBogies = new ArrayList<>();
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 78));
        passengerBogies.add(new Bogie("First Class", 24));
        
        System.out.println("Current Train Consist:");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
        
        // Key Concepts: stream(), map(), reduce(), and Method Reference
        // 1. stream() opens the pipeline.
        // 2. map() transforms the stream of Bogie objects into a stream of Integers.
        // 3. reduce(0, Integer::sum) starts at 0 and adds every integer together.
        int totalSeatingCapacity = passengerBogies.stream()
                .map(b -> b.getCapacity()) 
                .reduce(0, Integer::sum);
        
        // Key Requirement: Display the total seating capacity
        System.out.println("\nCalculated Metrics:");
        System.out.println("-> Total Seating Capacity: " + totalSeatingCapacity + " passengers");
    }
}