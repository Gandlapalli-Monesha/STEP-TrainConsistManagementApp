/**
 * UseCase1TrainApp.java
 *
 * Entry point for the Train Consist Management App.
 * Initializes the train consist and displays the initial summary.
 *
 * @author Your Name
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.List;

public class UseCase1TrainApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        // Initialize an empty train consist using ArrayList
        List<String> trainConsist = new ArrayList<>();

        // Display initial bogie count
        System.out.println("Initial bogie count: " + trainConsist.size());

        System.out.println("Train initialized successfully.");
    }
}