package org.example.processor;

import java.io.IOException;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Define input JSON and output CSV file paths
        String jsonInputPath = "data/publications.json";
        String csvOutputPath = "output/report.csv";

        // Create instances of our reader and writer classes
        JsonReader reader = new JsonReader();
        CsvWriter writer = new CsvWriter();

        System.out.println("Starting JSON to CSV conversion process...");

        try {
            // Read data from JSON file
            List<Publication> publications = reader.readPublications(jsonInputPath);
            System.out.println("Successfully read " + publications.size() + " publications from JSON.");

            // Write data to CSV file
            writer.writePublications(publications, csvOutputPath);
            System.out.println("Successfully wrote data to " + csvOutputPath);

        } catch (IOException e) {
            System.err.println("An error occurred during the process: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("Process finished.");
    }
}