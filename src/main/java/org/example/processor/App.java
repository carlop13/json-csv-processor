package org.example.processor;

import java.io.IOException;
import java.util.List;

/**
 * The main entry point for the JSON to CSV processing application.
 * This version accepts input and output file paths as command-line arguments,
 * making it a flexible and reusable tool.
 */
public class App {

    /**
     * The main method that executes the program.
     *
     * @param args Command line arguments. Expects two arguments:
     *             args[0] = path to the input JSON file.
     *             args[1] = path for the output CSV file.
     */
    public static void main(String[] args) {
        // Validate that the correct number of arguments are provided.
        if (args.length < 2) {
            System.err.println("ERROR: Missing required arguments.");
            System.err.println("Usage: java -jar <your-jar-file>.jar <input-json-path> <output-csv-path>");
            return;
        }

        // Use arguments for file paths.
        String jsonInputPath = args[0];
        String csvOutputPath = args[1];

        System.out.println("Starting JSON to CSV conversion process...");
        System.out.println("Input file: " + jsonInputPath);
        System.out.println("Output file: " + csvOutputPath);

        JsonReader reader = new JsonReader();
        CsvWriter writer = new CsvWriter();

        try {
            // Execute the read-transform-write workflow.
            List<Publication> publications = reader.readPublications(jsonInputPath);
            System.out.println("Successfully read " + publications.size() + " publications.");

            writer.writePublications(publications, csvOutputPath);
            System.out.println("Successfully wrote data to CSV.");

        } catch (IOException e) {
            System.err.println("An error occurred during file processing: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("Process finished.");
    }
}