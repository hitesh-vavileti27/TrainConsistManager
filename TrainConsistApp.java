import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TrainConsistApp {

    // Key Requirement & Concept: Custom Objects
    // We create a Bogie class to hold multiple properties (name and capacity)
    static class Bogie {
        private String name;
        private int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public String getName() { return name; }
        public int getCapacity() { return capacity; }

        // Overriding toString() makes it easy to print the object cleanly
        @Override
        public String toString() {
            return "[ " + name + " | Seats: " + capacity + " ]";
        }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 7: Sorting Objects with Comparator ---\n");
        
        // Key Requirement & Concept: Create a List<Bogie>
        List<Bogie> passengerBogies = new ArrayList<>();
        
        // Key Requirement: Add custom bogie objects with capacities
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 78));
        passengerBogies.add(new Bogie("First Class", 24));
        
        System.out.println("--- Unsorted Bogies (Insertion Order) ---");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
        
        // Key Requirement & Concept: Comparator, Lambda Expressions, and sort() Method
        // We tell Java EXACTLY how to sort these custom objects. 
        // The lambda expression (b -> b.getCapacity()) says: "For every bogie 'b', look at its capacity to decide the order."
        passengerBogies.sort(Comparator.comparingInt(b -> b.getCapacity()));
        
        System.out.println("\n--- Sorted Bogies (By Capacity, Ascending) ---");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
    }
}