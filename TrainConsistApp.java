import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    // Key Requirement: Create a Bogie class with type and cargo fields
    static class GoodsBogie {
        private String type;
        private String cargo;

        public GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }

        public String getType() { return type; }
        public String getCargo() { return cargo; }

        @Override
        public String toString() {
            return "[ Type: " + type + " | Cargo: " + cargo + " ]";
        }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 12: Safety Validation with allMatch() ---\n");
        
        // Key Requirement: Create a collection of goods bogies
        List<GoodsBogie> freightTrain = new ArrayList<>();
        freightTrain.add(new GoodsBogie("Open-Top", "Coal"));
        freightTrain.add(new GoodsBogie("Cylindrical", "Petroleum"));
        freightTrain.add(new GoodsBogie("Boxcar", "Electronics"));
        
        System.out.println("Inspecting Freight Train Formation:");
        for (GoodsBogie bogie : freightTrain) {
            System.out.println(bogie);
        }
        
        // Key Concepts: stream(), allMatch(), Lambda Expressions, and Conditional Logic
        // allMatch() evaluates every item. If even one returns 'false', the whole expression returns 'false'.
        System.out.println("\nExecuting Safety Protocol: Cylindrical bogies MUST carry Petroleum...");
        
        boolean isSafe = freightTrain.stream()
                .allMatch(bogie -> {
                    // Conditional logic checking our specific business rule
                    if (bogie.getType().equalsIgnoreCase("Cylindrical")) {
                        return bogie.getCargo().equalsIgnoreCase("Petroleum");
                    }
                    // If it's not a Cylindrical bogie, it passes this specific safety check
                    return true; 
                });
        
        // Key Requirement: Display whether the train is safety compliant
        if (isSafe) {
            System.out.println(">>> STATUS: [APPROVED] All safety checks passed. Train is cleared for departure.");
        } else {
            System.out.println(">>> STATUS: [REJECTED] Safety violation detected! Invalid cargo in a Cylindrical bogie.");
        }
        
        // --- Optional Demonstration of Failure ---
        // Let's add an unsafe bogie to show how short-circuiting catches the error.
        System.out.println("\n--- Adding an unsafe bogie to the consist ---");
        freightTrain.add(new GoodsBogie("Cylindrical", "Water"));
        System.out.println("Added: [ Type: Cylindrical | Cargo: Water ]");
        
        boolean isSafeAfterAddition = freightTrain.stream()
                .allMatch(bogie -> {
                    if (bogie.getType().equalsIgnoreCase("Cylindrical")) {
                        return bogie.getCargo().equalsIgnoreCase("Petroleum");
                    }
                    return true;
                });
                
        if (isSafeAfterAddition) {
            System.out.println(">>> STATUS: [APPROVED] Train is cleared for departure.");
        } else {
            System.out.println(">>> STATUS: [REJECTED] Safety violation detected! Invalid cargo configuration.");
        }
    }
}