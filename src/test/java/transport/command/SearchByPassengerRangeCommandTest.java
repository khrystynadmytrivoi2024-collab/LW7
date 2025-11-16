package test.java.transport.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import transport.java.command.SearchByPassengerRangeCommand;
import transport.model.Train;
import transport.model.Wagon;

import java.util.Collections;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class SearchByPassengerRangeCommandTest {
    private Train train;
    private SearchByPassengerRangeCommand command;

    @BeforeEach
    void setUp() {
        train = mock(Train.class);
    }

    @Test
    @DisplayName("Пошук за діапазоном пасажирів")
    void testSearchByPassengerRange() {
        Scanner scanner = mock(Scanner.class);
        command = new SearchByPassengerRangeCommand(train, scanner);

        Wagon wagon = mock(Wagon.class);
        when(train.findByPassengerRange(20, 40)).thenReturn(Collections.singletonList(wagon));

        command.execute("20 40");

        verify(train).findByPassengerRange(20, 40);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        command = new SearchByPassengerRangeCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("search_passengers"));
    }
}