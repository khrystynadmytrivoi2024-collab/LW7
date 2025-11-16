package test.java.transport.service;

import transport.model.*;
import transport.service.FileManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileManagerTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Збереження пасажирського потяга у файл")
    void testSavePassengerTrainToFile() {
        Train train = new PassengerTrain("Test Passenger Train");
        train.addWagon(new PassengerWagon(WagonType.KUPE, 30, 1000.0, ComfortLevel.MEDIUM));
        train.addWagon(new PassengerWagon(WagonType.LUX, 20, 800.0, ComfortLevel.HIGH));

        File testFile = new File(tempDir.toFile(), "test_save.txt");

        FileManager.saveTrainToFile(train, testFile.getAbsolutePath());

        assertTrue(testFile.exists());
        assertTrue(testFile.length() > 0);
    }

    @Test
    @DisplayName("Збереження вантажного потяга у файл")
    void testSaveFreightTrainToFile() {
        FreightTrain train = new FreightTrain("Test Freight Train");
        train.addWagon(new FreightWagon(15000.0, "Coal"));

        File testFile = new File(tempDir.toFile(), "test_freight_save.txt");

        FileManager.saveTrainToFile(train, testFile.getAbsolutePath());

        assertTrue(testFile.exists());
    }

    @Test
    @DisplayName("Збереження пустого потяга у файл")
    void testSaveEmptyTrainToFile() {
        Train train = new PassengerTrain("Empty Train");
        File testFile = new File(tempDir.toFile(), "test_empty.txt");

        FileManager.saveTrainToFile(train, testFile.getAbsolutePath());

        assertTrue(testFile.exists());
    }

    @Test
    @DisplayName("Завантаження потяга з неіснуючого файлу")
    void testLoadTrainFromNonExistentFile() {
        Train result = FileManager.loadTrainFromFile("non_existent_file.txt", "Default Train");

        assertNotNull(result);
        assertEquals("Default Train", result.getTrainName());
        assertTrue(result.getWagons().isEmpty());
    }

    @Test
    @DisplayName("Завантаження потяга з файлу")
    void testLoadTrainFromFile() throws Exception {
        File testFile = new File(tempDir.toFile(), "test_load.txt");

        try (PrintWriter writer = new PrintWriter(new FileWriter(testFile))) {
            writer.println("PassengerWagon;KUPE;30;1000.00;MEDIUM");
            writer.println("PassengerWagon;LUX;20;800.00;HIGH");
        }

        Train result = FileManager.loadTrainFromFile(testFile.getAbsolutePath(), "Loaded Train");

        assertNotNull(result);
        assertEquals("Loaded Train", result.getTrainName());
        assertEquals(2, result.getWagons().size());
    }

    @Test
    @DisplayName("Завантаження потяга з порожнього файлу")
    void testLoadTrainFromEmptyFile() throws Exception {
        File testFile = new File(tempDir.toFile(), "test_empty.txt");
        testFile.createNewFile();

        Train result = FileManager.loadTrainFromFile(testFile.getAbsolutePath(), "Empty Train");

        assertNotNull(result);
        assertEquals("Empty Train", result.getTrainName());
        assertTrue(result.getWagons().isEmpty());
    }

    @Test
    @DisplayName("Завантаження потяга з файлу з некоректними даними")
    void testLoadTrainFromFileWithInvalidData() throws Exception {
        File testFile = new File(tempDir.toFile(), "test_invalid.txt");

        try (PrintWriter writer = new PrintWriter(new FileWriter(testFile))) {
            writer.println("INVALID_LINE_FORMAT");
            writer.println("PassengerWagon;INVALID_TYPE;not_number;not_number;INVALID_COMFORT");
            writer.println("PassengerWagon;KUPE;30;1000.00;MEDIUM");
        }

        Train result = FileManager.loadTrainFromFile(testFile.getAbsolutePath(), "Test Train");

        assertNotNull(result);
        assertEquals(1, result.getWagons().size());
    }
}