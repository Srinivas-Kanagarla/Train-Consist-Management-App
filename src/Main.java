import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        // 1. Create a LinkedList for the consist
        LinkedList<String> trainConsist = new LinkedList<>();

        // 2. Add initial bogies
        // Requirement: Engine, Sleeper, AC, Cargo, Guard
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Consist: " + trainConsist);

        // 3. Insert a Pantry Car at position 2 (Index 2)
        // This shifts the existing AC bogie and those after it
        System.out.println("Action: Inserting 'Pantry Car' at position 2...");
        trainConsist.add(2, "Pantry Car");

        // 4. Remove the first and last bogie
        System.out.println("Action: Detaching first bogie (" + trainConsist.getFirst() + ")...");
        trainConsist.removeFirst();

        System.out.println("Action: Detaching last bogie (" + trainConsist.getLast() + ")...");
        trainConsist.removeLast();

        // 5. Display the final ordered train consist
        System.out.println("\n--- Final Ordered Train Consist ---");
        System.out.println(trainConsist);
        System.out.println("Total Bogies remaining: " + trainConsist.size());
    }
}
