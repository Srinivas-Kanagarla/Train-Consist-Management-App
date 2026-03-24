import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. Create a LinkedHashSet to represent the train formation
        Set<String> trainFormation = new LinkedHashSet<>();

        System.out.println("=== Train Formation (LinkedHashSet) ===");

        // 2. Attach bogies in a specific sequence
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        System.out.println("Current Formation: " + trainFormation);

        // 3. Attempt to attach a duplicate bogie (Sleeper)
        System.out.println("\nAction: Attempting to re-attach 'Sleeper' bogie...");
        boolean isAdded = trainFormation.add("Sleeper");

        if (!isAdded) {
            System.out.println("System: 'Sleeper' is already part of the consist. Duplicate ignored.");
        }

        // 4. Display final formation
        // Notice: The order remains Engine -> Sleeper -> Cargo -> Guard
        System.out.println("\n--- Final Train Formation Order ---");
        int count = 1;
        for (String bogie : trainFormation) {
            System.out.println("Position " + count + ": " + bogie);
            count++;
        }

        System.out.println("\nTotal Unique Bogies: " + trainFormation.size());
    }
}