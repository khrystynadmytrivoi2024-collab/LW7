package test.java.transport.command;

import transport.java.command.AddWagonCommand;
import transport.model.Train;
import transport.model.PassengerTrain;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.io.ByteArrayInputStream;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AddWagonCommandTest {
    private AddWagonCommand command;

    @BeforeEach
    void setUp() {
        Train train = new PassengerTrain("Test Train");
        // Створюємо Scanner з фіксованим вводом, щоб уникнути "зависання"
        String simulatedInput = "1\nTest Train\n30\n1000\n2\n"; // Приклад вводу
        Scanner scanner = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        command = new AddWagonCommand(train, scanner);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("add"));
        assertTrue(description.contains("Додати"));
    }

    @Test
    @DisplayName("Тестування з мокованим потягом")
    void testWithMockedTrain() {
        Train mockedTrain = mock(Train.class);
        when(mockedTrain.getWagons()).thenReturn(java.util.List.of());

        // Scanner з фіксованим вводом, щоб команда не чекала вводу
        String simulatedInput = "1\nTest\n20\n500\n2\n";
        Scanner scanner = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));

        AddWagonCommand mockedCommand = new AddWagonCommand(mockedTrain, scanner);

        // Виконуємо команду - вона не повинна "висити"
        assertDoesNotThrow(() -> mockedCommand.execute(""));

        verify(mockedTrain, atLeastOnce()).getWagons();
    }

    @Test
    @DisplayName("Тестування з аргументами команди")
    void testExecuteWithArgs() {
        // Мокаємо потяг
        Train mockedTrain = mock(Train.class);
        when(mockedTrain.getWagons()).thenReturn(java.util.List.of());

        // Scanner з фіксованим вводом
        String simulatedInput = "\n"; // Порожній ввод для сканера
        Scanner scanner = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));

        AddWagonCommand mockedCommand = new AddWagonCommand(mockedTrain, scanner);

        // Виконуємо команду з аргументами
        assertDoesNotThrow(() -> mockedCommand.execute("test_args"));

        verify(mockedTrain, atLeastOnce()).getWagons();
    }

    @Test
    @DisplayName("Тестування створення команди")
    void testCommandCreation() {
        assertNotNull(command);
        assertNotNull(command.getDescription());
    }
}