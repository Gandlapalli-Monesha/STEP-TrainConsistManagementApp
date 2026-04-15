/**
 * UseCase2PassengerBogies.java
 *
 * Demonstrates adding, removing, and checking passenger bogies
 * using ArrayList operations in the Train Consist Management App.
 *
 * @author Your Name
 * @version 2.0
 */

import java.util.ArrayList;
import java.util.List;

public class UseCase2PassengerBogies {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        // Initialize passenger bogies list
        List<String> passengerBogies = new ArrayList<>();

        // Add bogies dynamically
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // Display bogies after insertion
        System.out.println("\nPassenger bogies after insertion:");
        System.out.println(passengerBogies);

        // Remove one bogie (AC Chair)
        passengerBogies.remove("AC Chair");

        // Check if Sleeper exists
        boolean hasSleeper = passengerBogies.contains("Sleeper");
        System.out.println("\nDoes Sleeper bogie exist? " + hasSleeper);

        // Display final bogie list
        System.out.println("\nFinal passenger bogies:");
        System.out.println(passengerBogies);

        System.out.println("\nProgram continues...");
    }
}