import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainConsistApp {

    // Setup: Basic Bogie class for testing
    static class Bogie {
        private String name;
        private int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public int getCapacity() { return capacity; }
    }

    public static void main(String[] args) {
        
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- Use Case 13: Performance Benchmarking ---\n");
        
        // Setup: Create a massive collection of bogies for testing
        System.out.println("Generating 1,000,000 test bogies...");
        List<Bogie> testBogies = new ArrayList<>();
        for (int i = 0; i < 1000000; i++) {
            // Alternate capacities between 40 and 70
            testBogies.add(new Bogie("Bogie-" + i, (i % 2 == 0) ? 40 : 70));
        }
        
        System.out.println("Test data generated. Starting benchmark...\n");

        // ==========================================
        // Test 1: Traditional Loop-Based Processing
        // ==========================================
        long loopStart = System.nanoTime(); // Key Concept: System.nanoTime()
        
        List<Bogie> loopFiltered = new ArrayList<>();
        for (Bogie b : testBogies) {
            if (b.getCapacity() > 50) {
                loopFiltered.add(b);
            }
        }
        
        long loopEnd = System.nanoTime();
        long loopDuration = loopEnd - loopStart; // Key Concept: Compute elapsed time

        // ==========================================
        // Test 2: Declarative Stream-Based Processing
        // ==========================================
        long streamStart = System.nanoTime(); 
        
        List<Bogie> streamFiltered = testBogies.stream()
                .filter(b -> b.getCapacity() > 50)
                .collect(Collectors.toList());
                
        long streamEnd = System.nanoTime();
        long streamDuration = streamEnd - streamStart; 

        // ==========================================
        // Display Results
        // ==========================================
        System.out.println("--- Benchmark Results (Filtering Capacity > 50) ---");
        System.out.println("Items matched: " + loopFiltered.size());
        
        // Displaying in both nanoseconds (for micro-measurement) and milliseconds (for human readability)
        System.out.println("Loop-Based Execution Time:   " + loopDuration + " ns (" + (loopDuration / 1_000_000) + " ms)");
        System.out.println("Stream-Based Execution Time: " + streamDuration + " ns (" + (streamDuration / 1_000_000) + " ms)");
    }
}