import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    // Key Requirement & Concept: Create a custom exception class
    // Extending 'Exception' makes this a "Checked Exception", meaning Java will 
    // force the developer to handle it using a try-catch block.
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    // Setup: Bogie class with Fail-Fast Validation
    static class PassengerBogie {
        private String name;
        private int capacity;

        // Key Requirement: Declare the constructor with 'throws'
        public PassengerBogie(String name, int capacity) throws InvalidCapacityException {
            
            // Key Requirement: Validate capacity and use the 'throw' keyword
            if (capacity <= 0) {
                throw new InvalidCapacityException("Capacity must be greater than zero. Received: " + capacity + " for bogie '" + name + "'");
            }
            
            // If validation passes, construct the object
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return "[ " + name + " | Seats: " + capacity + " ]";
        }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 14: Custom Exceptions & Validation ---\n");
        
        List<PassengerBogie> trainConsist = new ArrayList<>();
        
        System.out.println("Assembling train with strict capacity rules...\n");
        
        // Because the constructor throws a Checked Exception, we MUST wrap it in a try-catch block
        try {
            System.out.println("Attempting to add 'Sleeper'...");
            trainConsist.add(new PassengerBogie("Sleeper", 72));
            System.out.println("[SUCCESS] Sleeper added.");
            
            System.out.println("Attempting to add 'AC Chair'...");
            trainConsist.add(new PassengerBogie("AC Chair", 78));
            System.out.println("[SUCCESS] AC Chair added.");
            
            System.out.println("Attempting to add 'Defective Coach' with 0 capacity...");
            // This line will fail and instantly jump to the catch block
            trainConsist.add(new PassengerBogie("Defective Coach", 0));
            
            // This code will never be executed because the exception interrupts the flow
            System.out.println("[SUCCESS] Defective Coach added.");
            
        } catch (InvalidCapacityException e) {
            // Catching our custom exception and handling it gracefully
            System.out.println("\n>>> SECURITY ALERT: " + e.getMessage());
            System.out.println(">>> ACTION: Assembly halted. Corrupted bogie rejected.");
        }
        
        // Key Requirement: Ensure invalid bogies are never added
        System.out.println("\n--- Final Train Consist (Safe & Validated) ---");
        for (PassengerBogie bogie : trainConsist) {
            System.out.println(bogie);
        }
    }
}