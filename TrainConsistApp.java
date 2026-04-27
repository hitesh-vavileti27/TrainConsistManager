public class TrainConsistApp {

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 16: Sorting with Bubble Sort Algorithm ---\n");
        
        // Key Requirement: Create an array of passenger bogie capacities
        int[] capacities = {78, 24, 100, 72, 40};
        
        System.out.println("--- Original Unsorted Capacities ---");
        printArray(capacities);
        
        // Key Concepts: Bubble Sort Algorithm, Nested Loop Processing, and Swapping Logic
        int n = capacities.length;
        
        // Outer loop controls the number of passes
        for (int i = 0; i < n - 1; i++) {
            
            // Inner loop handles the adjacent comparisons for each pass
            // We subtract 'i' because the last 'i' elements are already sorted and bubbled up
            for (int j = 0; j < n - i - 1; j++) {
                
                // Key Requirement: Compare adjacent values
                if (capacities[j] > capacities[j + 1]) {
                    
                    // Key Requirement: Swap values when left element is greater than right element
                    // We need a temporary variable so we don't overwrite our data!
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }
        
        // Key Requirement: Display the sorted capacities (No Arrays.sort() used!)
        System.out.println("\n--- Sorted Capacities (Ascending) ---");
        printArray(capacities);
    }

    // Helper method to keep our main code clean
    private static void printArray(int[] arr) {
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }
}