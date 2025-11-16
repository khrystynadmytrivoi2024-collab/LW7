package test.java.transport.command;

import transport.java.command.ShowTrainCommand;
import transport.model.Train;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShowTrainCommandTest {
    @Mock
    private Train train;

    private ShowTrainCommand command;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        command = new ShowTrainCommand(train);
    }

    @Test
    @DisplayName("Показ потяга")
    void testShowTrain() {
        when(train.toString()).thenReturn("Train Info");

        command.execute("");

        verify(train, times(1)).toString();
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("show"));
        assertTrue(description.contains("Показати"));
    }
}