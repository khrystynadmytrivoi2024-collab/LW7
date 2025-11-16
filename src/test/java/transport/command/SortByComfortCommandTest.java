package test.java.transport.command;

import transport.java.command.SortByComfortCommand;
import transport.model.Train;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SortByComfortCommandTest {
    @Mock
    private Train train;

    private SortByComfortCommand command;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        command = new SortByComfortCommand(train);
    }

    @Test
    @DisplayName("Сортування вагонів за комфортом")
    void testSortByComfort() {
        when(train.toString()).thenReturn("Sorted Train");

        command.execute("");

        verify(train).sortByComfort();
        verify(train).toString();
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("sort"));
    }
}