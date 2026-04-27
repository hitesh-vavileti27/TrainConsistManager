public class TrainConsistApp {

    // Key Requirement & Concept: Create a Custom Runtime Exception
    // Extending RuntimeException makes this an "Unchecked Exception". 
    // Java does not force the developer to declare it in the method signature with 'throws'.
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // Setup: GoodsBogie class with assignment logic
    static class GoodsBogie {
        private String bogieId;
        private String shape;
        private String cargo;

        public GoodsBogie(String bogieId, String shape) {
            this.bogieId = bogieId;
            this.shape = shape;
            this.cargo = "Empty"; // Default state
        }

        public String getBogieId() { return bogieId; }

        // Key Requirement: Validate cargo and shape compatibility
        public void assignCargo(String newCargo) {
            System.out.println("Attempting to load '" + newCargo + "' into a " + shape + " bogie...");
            
            if (shape.equalsIgnoreCase("Rectangular") && newCargo.equalsIgnoreCase("Petroleum")) {
                // Key Concept: throw Keyword used for Unchecked Exception
                throw new CargoSafetyException("CRITICAL SAFETY VIOLATION: Petroleum cannot be stored in a Rectangular bogie due to sloshing risks!");
            }
            
            this.cargo = newCargo;
            System.out.println(">>> [APPROVED] Cargo successfully loaded.");
        }

        @Override
        public String toString() {
            return "[ Bogie: " + bogieId + " | Shape: " + shape + " | Cargo: " + cargo + " ]";
        }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 15: Graceful Error Handling with try-catch-finally ---\n");
        
        GoodsBogie boxcar = new GoodsBogie("GB-101", "Rectangular");
        System.out.println("Initial State: " + boxcar + "\n");
        
        // --- Scenario 1: Safe Assignment ---
        // Key Concept: try-catch-finally structure
        try {
            boxcar.assignCargo("Coal");
        } catch (CargoSafetyException e) {
            System.out.println(">>> [DENIED] " + e.getMessage());
        } finally {
            // Key Concept: finally Block always executes
            System.out.println("[SYSTEM LOG] Assignment operation closed for " + boxcar.getBogieId() + ".\n");
        }
        
        // --- Scenario 2: Unsafe Assignment ---
        try {
            boxcar.assignCargo("Petroleum");
        } catch (CargoSafetyException e) {
            // We catch the exception here so the app doesn't crash!
            System.out.println(">>> [DENIED] " + e.getMessage());
        } finally {
            System.out.println("[SYSTEM LOG] Assignment operation closed for " + boxcar.getBogieId() + ".\n");
        }
        
        // Key Requirement: Ensure the application continues after failure
        System.out.println("--- System Check ---");
        System.out.println("System is still online and functional.");
        System.out.println("Final State: " + boxcar);
    }
}