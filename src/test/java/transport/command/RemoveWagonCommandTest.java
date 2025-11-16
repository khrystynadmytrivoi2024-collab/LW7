package test.java.transport.command;

import transport.java.command.RemoveWagonCommand;
import transport.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RemoveWagonCommandTest {
    private Train train;
    private RemoveWagonCommand command;

    @BeforeEach
    void setUp() {
        train = new PassengerTrain("Test Train");
        train.addWagon(new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM));
        train.addWagon(new PassengerWagon(WagonType.LUX, 20, 800, ComfortLevel.HIGH));

        Scanner scanner = new Scanner(System.in);
        command = new RemoveWagonCommand(train, scanner);
    }

    @Test
    @DisplayName("Видалення вагону за індексом через аргументи")
    void testRemoveWagonWithArgs() {
        assertEquals(2, train.getWagons().size());

        command.execute("0");

        assertEquals(1, train.getWagons().size());
        assertEquals(WagonType.LUX, ((PassengerWagon)train.getWagons().getFirst()).getWagonType());
    }

    @Test
    @DisplayName("Спроба видалення неіснуючого вагону")
    void testRemoveInvalidWagon() {
        assertEquals(2, train.getWagons().size());

        command.execute("5"); // Неіснуючий індекс

        // Кількість вагонів не повинна змінитися
        assertEquals(2, train.getWagons().size());
    }

    @Test
    @DisplayName("Обробка некоректного індексу")
    void testRemoveWithInvalidIndexFormat() {
        assertDoesNotThrow(() -> command.execute("invalid"));
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("remove"));
        assertTrue(description.contains("Видалити"));
    }

    @Test
    @DisplayName("Тестування з мокованим потягом")
    void testWithMockedTrain() {
        // Мокаємо потяг
        Train mockedTrain = mock(Train.class);
        when(mockedTrain.getWagons()).thenReturn(java.util.List.of());

        // Створюємо команду з мокованим потягом
        RemoveWagonCommand mockedCommand = new RemoveWagonCommand(mockedTrain, new Scanner(System.in));

        // Виконуємо команду
        mockedCommand.execute("0");

        // Перевіряємо, що метод removeWagon не викликався (бо немає вагонів)
        verify(mockedTrain, never()).removeWagon(anyInt());
    }

    @Test
    @DisplayName("Тестування з мокованим Scanner")
    void testWithMockedScanner() {
        // Мокаємо Scanner
        Scanner mockedScanner = mock(Scanner.class);
        when(mockedScanner.hasNextInt()).thenReturn(true);
        when(mockedScanner.nextInt()).thenReturn(0);

        // Створюємо команду з мокованим Scanner
        RemoveWagonCommand commandWithMockedScanner = new RemoveWagonCommand(train, mockedScanner);

        // Виконуємо команду без аргументів (буде використовувати Scanner)
        commandWithMockedScanner.execute("");

        // Перевіряємо, що Scanner використовувався
        verify(mockedScanner, atLeastOnce()).hasNextInt();
        verify(mockedScanner, atLeastOnce()).nextInt();
    }
}