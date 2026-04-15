/**
 * UseCase4LinkedListConsist.java
 *
 * Demonstrates train consist management using LinkedList.
 * Shows insertion at head, tail, and middle, plus removal operations.
 *
 * @author Your Name
 * @version 4.0
 */

import java.util.LinkedList;

public class UseCase4LinkedListConsist {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        // Initialize train consist using LinkedList
        LinkedList<String> trainConsist = new LinkedList<>();

        // Add bogies in order
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("\nInitial train consist:");
        System.out.println(trainConsist);

        // Insert Pantry Car at position 2 (index starts at 0)
        trainConsist.add(2, "Pantry Car");

        System.out.println("\nAfter inserting Pantry Car at position 2:");
        System.out.println(trainConsist);

        // Remove first and last bogie
        trainConsist.removeFirst();
        trainConsist.removeLast();

        System.out.println("\nFinal train consist after removing first and last bogie:");
        System.out.println(trainConsist);

        System.out.println("\nProgram continues...");
    }
}