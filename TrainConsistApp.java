public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 19: Optimized Lookup with Binary Search ---\n");
        
        // Key Requirement & Concept: Sorted Data Precondition
        // Binary search fundamentally breaks if the array is not ordered!
        String[] sortedBogieIds = {"B-102", "B-211", "B-305", "B-404", "B-999"};
        
        String searchKey = "B-404";
        System.out.println("Initiating Binary Search for Bogie ID: [" + searchKey + "]\n");
        
        // Key Requirement: Initialize low and high indexes
        int low = 0;
        int high = sortedBogieIds.length - 1;
        
        boolean found = false;
        int indexFound = -1;
        int steps = 0;
        
        // Key Requirement: Stop when found or when range is exhausted (low > high)
        while (low <= high) {
            steps++;
            
            // Key Requirement: Compute mid index correctly
            // (low + high) / 2 works, but low + (high - low) / 2 prevents integer overflow in massive arrays
            int mid = low + (high - low) / 2; 
            
            System.out.println("Step " + steps + ": Checking index " + mid + " (Value: " + sortedBogieIds[mid] + ")");
            
            // Key Requirement: Compare key with mid element using compareTo()
            int comparisonResult = searchKey.compareTo(sortedBogieIds[mid]);
            
            if (comparisonResult == 0) {
                // Match found!
                found = true;
                indexFound = mid;
                break;
            } else if (comparisonResult > 0) {
                // Key Concept: Adjust search range (Ignore the left half)
                // searchKey is alphabetically "greater" than the mid value
                System.out.println(" -> '" + searchKey + "' is greater. Moving search to the upper half.");
                low = mid + 1;
            } else {
                // Key Concept: Adjust search range (Ignore the right half)
                // searchKey is alphabetically "smaller" than the mid value
                System.out.println(" -> '" + searchKey + "' is smaller. Moving search to the lower half.");
                high = mid - 1;
            }
        }
        
        // Key Requirement: Display the result
        System.out.println("\n--- Search Results ---");
        if (found) {
            System.out.println(">>> [SUCCESS] Bogie " + searchKey + " located at position index " + indexFound + ".");
            System.out.println(">>> Found in just " + steps + " step(s).");
        } else {
            System.out.println(">>> [NOT FOUND] Bogie " + searchKey + " is not attached to this train.");
        }
    }
}