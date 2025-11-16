package test.java.transport.command;

import transport.java.command.SearchByMinBaggageCommand;
import transport.model.Train;
import transport.model.Wagon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.Collections;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SearchByMinBaggageCommandTest {
    private Train train;
    private SearchByMinBaggageCommand command;

    @BeforeEach
    void setUp() {
        train = mock(Train.class);
    }

    @Test
    @DisplayName("Пошук за мінімальною вагою через аргументи")
    void testSearchByMinBaggageWithArgs() {
        Scanner scanner = mock(Scanner.class);
        command = new SearchByMinBaggageCommand(train, scanner);

        Wagon wagon = mock(Wagon.class);
        when(train.searchByMinBaggage(1000.0)).thenReturn(Collections.singletonList(wagon));

        command.execute("1000");

        verify(train).searchByMinBaggage(1000.0);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        command = new SearchByMinBaggageCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("search_baggage"));
    }
}