import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Create a HashMap to store Bogie-to-Capacity mapping
        // Key: Bogie Name (String), Value: Capacity (Integer)
        Map<String, Integer> bogieCapacities = new HashMap<>();

        System.out.println("=== Bogie Capacity Mapping System ===");

        // 2. Use put() to associate bogies with their seating/load capacity
        bogieCapacities.put("Sleeper", 72);
        bogieCapacities.put("AC Chair", 56);
        bogieCapacities.put("First Class", 24);
        bogieCapacities.put("General", 90);

        // 3. Iterate through the map using entrySet()
        System.out.println("\nBogie Type      |  Capacity");
        System.out.println("----------------------------");

        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            System.out.printf("%-15s |  %d seats\n", entry.getKey(), entry.getValue());
        }

        // 4. Demonstrate Fast Lookup
        String searchKey = "AC Chair";
        if (bogieCapacities.containsKey(searchKey)) {
            System.out.println("\nQuick Lookup: " + searchKey + " capacity is " + bogieCapacities.get(searchKey));
        }

        System.out.println("\nStatus: Mapping complete.");
    }
}