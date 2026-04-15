/**
 * UseCase3UniqueBogieIDs.java
 *
 * Demonstrates enforcing uniqueness of bogie IDs
 * using HashSet in the Train Consist Management App.
 *
 * @author Your Name
 * @version 3.0
 */

import java.util.HashSet;
import java.util.Set;

public class UseCase3UniqueBogieIDs {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        // Initialize a HashSet for bogie IDs
        Set<String> bogieIDs = new HashSet<>();

        // Add bogie IDs (including duplicates)
        bogieIDs.add("Bogie-101");
        bogieIDs.add("Bogie-102");
        bogieIDs.add("Bogie-103");
        bogieIDs.add("Bogie-101"); // duplicate
        bogieIDs.add("Bogie-104");
        bogieIDs.add("Bogie-102"); // duplicate

        // Display unique bogie IDs
        System.out.println("\nUnique Bogie IDs in the train:");
        for (String id : bogieIDs) {
            System.out.println(id);
        }

        System.out.println("\nProgram continues...");
    }
}