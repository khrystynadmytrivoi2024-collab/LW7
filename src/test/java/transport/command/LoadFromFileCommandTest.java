package test.java.transport.command;

import transport.java.command.LoadFromFileCommand;
import transport.model.Train;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoadFromFileCommandTest {
    private Train train;
    private LoadFromFileCommand command;

    @BeforeEach
    void setUp() {
        train = mock(Train.class);
        command = new LoadFromFileCommand("test.txt", train);
    }

    @Test
    @DisplayName("Перевірка створення команди")
    void testCommandCreation() {
        assertNotNull(command);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("load"));
    }

    @Test
    @DisplayName("Виконання команди")
    void testExecute() {
        assertDoesNotThrow(() -> command.execute(""));
    }

    @Test
    @DisplayName("Отримання поточного потяга")
    void testGetCurrentTrain() {
        assertEquals(train, command.getCurrentTrain());
    }
}