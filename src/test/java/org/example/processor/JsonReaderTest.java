package org.example.processor;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest {

    @Test
    void testReadPublicationsSuccessfully() {
        JsonReader reader = new JsonReader();
        // Place a test file in src/test/resources/test_publications.json
        String testFilePath = "src/test/resources/test_publications.json";

        assertDoesNotThrow(() -> {
            List<Publication> publications = reader.readPublications(testFilePath);
            assertNotNull(publications); // Check if the list is not null
            assertEquals(1, publications.size()); // Check if it found one publication
            assertEquals("T-001", publications.get(0).getPublication_id()); // Check data integrity
        });
    }

    @Test
    void testReadPublicationsFileNotFound() {
        JsonReader reader = new JsonReader();
        String nonExistentFile = "path/to/nonexistent/file.json";

        // Check that an IOException is thrown when the file is not found
        assertThrows(IOException.class, () -> {
            reader.readPublications(nonExistentFile);
        });
    }
}