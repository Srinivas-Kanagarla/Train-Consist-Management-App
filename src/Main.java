import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize the ArrayList for Passenger Bogies
        List<String> passengerBogies = new ArrayList<>();

        // 2. Add Bogies: Sleeper, AC Chair, First Class
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Initial Train Consist: " + passengerBogies);

        // 3. Remove one bogie (e.g., AC Chair)
        System.out.println("\nAction: Detaching 'AC Chair' bogie...");
        passengerBogies.remove("AC Chair");

        // 4. Use contains() to check for existence
        System.out.println("Checking for 'Sleeper' bogie...");
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("Result: Sleeper bogie is attached to the train.");
        } else {
            System.out.println("Result: Sleeper bogie not found.");
        }

        // 5. Print Final List State
        System.out.println("\nFinal Train Consist: " + passengerBogies);
        System.out.println("Total Bogie Count: " + passengerBogies.size());
    }
}