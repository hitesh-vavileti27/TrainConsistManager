public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 18: Unsorted Lookup with Linear Search ---\n");
        
        // Key Requirement: Create an array of bogie IDs (Notice they are completely unsorted)
        String[] bogieIds = {"B-404", "B-102", "B-999", "B-305", "B-211"};
        
        // Key Requirement: Accept a bogie ID to search
        String searchKey = "B-999";
        
        System.out.println("Initiating search for Bogie ID: [" + searchKey + "]...\n");
        
        boolean found = false;
        int indexFound = -1;
        
        // Key Requirement & Concept: Traverse the array using a sequential loop
        for (int i = 0; i < bogieIds.length; i++) {
            System.out.println("Checking index " + i + ": " + bogieIds[i]);
            
            // Key Requirement & Concept: Compare each ID using equals()
            if (bogieIds[i].equals(searchKey)) {
                found = true;
                indexFound = i;
                
                // Key Concept: Early Termination
                // We found it! No need to keep searching the rest of the train.
                break; 
            }
        }
        
        // Key Requirement: Print whether the bogie exists
        System.out.println("\n--- Search Results ---");
        if (found) {
            System.out.println(">>> [SUCCESS] Bogie " + searchKey + " located at position index " + indexFound + ".");
        } else {
            System.out.println(">>> [NOT FOUND] Bogie " + searchKey + " is not attached to this train.");
        }
    }
}