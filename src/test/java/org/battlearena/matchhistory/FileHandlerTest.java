package org.battlearena.matchhistory;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileHandlerTest {
    FileHandler fileHandler;
    String path;

    @BeforeEach
    void setUp() {
        path = "matchhistory_test.txt";
        fileHandler = new FileHandler(path);
    }

    @AfterEach
    void tearDown() {
        assertDoesNotThrow(() -> {
            Files.deleteIfExists(Path.of(path));
        });
    }

    @Test
    void writeToFileShouldCreateFileIfNotExistsAndWriteContent() {
        String content = "Winner: Picard | Number of turns: 3";

        boolean actual = fileHandler.writeToFile(content);

        assertDoesNotThrow(() -> {
            assertEquals(content, Files.readAllLines(Path.of(path)).getFirst());
        });

        assertTrue(actual);
    }

    @Test
    void getFileContentsShouldReturnFileContents() {
        List<String> expected = new ArrayList<>();
        expected.add("Winner: Picard | Number of turns: 3");
        expected.add("Winner: Computer | Number of turns: 21");
        expected.add("Winner: Picard | Number of turns: 5");

        assertDoesNotThrow(() -> {
            if (!Files.exists(Path.of(path))) {
                Files.createFile(Path.of(path));
            }
            for (String line : expected) {
                Files.writeString(Path.of(path), line + System.lineSeparator(), StandardOpenOption.APPEND);
            }

            List<String> actual = fileHandler.getFileContents();
            assertEquals(expected, actual);
        });
    }
}
