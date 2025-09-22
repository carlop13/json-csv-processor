package org.example.processor;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter {

    public void writePublications(List<Publication> publications, String filePath) throws IOException {
        // Use try-with-resources to ensure FileWriter and CSVPrinter are closed automatically
        try (
                FileWriter writer = new FileWriter(filePath);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT
                        .withHeader("ID", "Title", "Authors", "Year"))
        ) {
            for (Publication pub : publications) {
                // Join authors list into a single string, e.g., "Author 1; Author 2"
                String authors = String.join("; ", pub.getAuthors());
                csvPrinter.printRecord(pub.getPublication_id(), pub.getTitle(), authors, pub.getYear());
            }
            csvPrinter.flush(); // Ensure all data is written to the file
        }
    }
}