import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize the HashSet to track unique Bogie IDs
        Set<String> bogieIds = new HashSet<>();

        System.out.println("=== Train Bogie ID Tracker ===");

        // 2. Adding unique IDs
        bogieIds.add("B-101");
        bogieIds.add("B-102");
        bogieIds.add("B-103");

        // 3. Attempting to add a duplicate ID
        System.out.println("Action: Attempting to add duplicate ID 'B-101'...");
        boolean isAdded = bogieIds.add("B-101");

        if (!isAdded) {
            System.out.println("System: Duplicate ID detected. 'B-101' was ignored.");
        }

        // 4. Display the set of unique IDs
        System.out.println("\nTotal Unique Bogies: " + bogieIds.size());
        System.out.println("Registered Bogie IDs: " + bogieIds);

        // Note: The order in the output might differ from the insertion order
        System.out.println("\nStatus: Uniqueness constraints enforced.");
    }
}