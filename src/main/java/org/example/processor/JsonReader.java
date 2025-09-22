package org.example.processor;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class JsonReader {

    public List<Publication> readPublications(String filePath) throws IOException {
        // ObjectMapper is the core class from Jackson for JSON processing.
        ObjectMapper objectMapper = new ObjectMapper();
        File jsonFile = new File(filePath);

        // Explicitly check for file existence to provide a clearer error message.
        if (!jsonFile.exists()) {
            throw new FileNotFoundException("Error: The file was not found at path: " + filePath);
        }

        // Use readValue with a TypeReference to correctly deserialize the JSON array into a generic List.
        return objectMapper.readValue(jsonFile, new TypeReference<List<Publication>>() {});
    }

}
