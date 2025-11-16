package test.java.transport.command;

import transport.java.command.StatisticsCommand;
import transport.model.Train;
import transport.model.Wagon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StatisticsCommandTest {
    @Mock
    private Train train;

    @Mock
    private Wagon wagon;

    private StatisticsCommand command;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        command = new StatisticsCommand(train);
    }

    @Test
    @DisplayName("Показ статистики")
    void testShowStatistics() {
        when(train.totalPassengers()).thenReturn(50);
        when(train.totalBaggage()).thenReturn(1800.0);
        when(train.averagePassengers()).thenReturn(25.0);
        when(train.getMostLoaded()).thenReturn(wagon);
        when(train.getMostComfortable()).thenReturn(wagon);

        command.execute("");

        verify(train, times(1)).totalPassengers();
        verify(train, times(1)).totalBaggage();
        verify(train, times(1)).averagePassengers();
        verify(train, times(1)).getMostLoaded();
        verify(train, times(1)).getMostComfortable();
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("stats"));
        assertTrue(description.contains("статистику"));
    }
}