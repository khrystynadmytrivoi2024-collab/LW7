package test.java.transport.command;

import transport.java.command.SearchByComfortCommand;
import transport.model.Train;
import transport.model.Wagon;
import transport.model.ComfortLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.Collections;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SearchByComfortCommandTest {
    private Train train;
    private Wagon wagon;
    private SearchByComfortCommand command;

    @BeforeEach
    void setUp() {
        train = mock(Train.class);
        wagon = mock(Wagon.class);
    }

    @Test
    @DisplayName("Пошук за комфортом через аргументи")
    void testSearchByComfortWithArgs() {
        Scanner scanner = mock(Scanner.class);
        command = new SearchByComfortCommand(train, scanner);

        when(train.searchByComfort(ComfortLevel.HIGH)).thenReturn(Collections.singletonList(wagon));

        command.execute("HIGH");

        verify(train).searchByComfort(ComfortLevel.HIGH);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        command = new SearchByComfortCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("search_comfort"));
    }
}