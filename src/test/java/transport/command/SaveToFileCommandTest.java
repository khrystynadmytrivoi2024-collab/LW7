package test.java.transport.command;

import transport.java.command.SaveToFileCommand;
import transport.model.Train;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SaveToFileCommandTest {

    @Test
    @DisplayName("Перевірка створення команди")
    void testCommandCreation() {
        Train train = mock(Train.class);
        SaveToFileCommand command = new SaveToFileCommand(train, "test.txt");
        assertNotNull(command);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Train train = mock(Train.class);
        SaveToFileCommand command = new SaveToFileCommand(train, "test.txt");

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("save"));
    }

    @Test
    @DisplayName("Виконання команди")
    void testExecute() {
        Train train = mock(Train.class);
        SaveToFileCommand command = new SaveToFileCommand(train, "test.txt");

        assertDoesNotThrow(() -> command.execute(""));
    }
}