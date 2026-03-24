import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Print Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // 2. Initialize the Train Consist (Empty List)
        // We use String to represent bogies for now (e.g., "Engine", "Coach")
        List<String> trainConsist = new ArrayList<>();

        // 3. Display Initial State
        System.out.println("Status: Train initialized.");
        System.out.println("Initial Bogie Count: " + trainConsist.size());

        // 4. Placeholder for future flow
        System.out.println("System ready for bogie assignment.");
    }
}