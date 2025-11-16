package test.java.transport.command;

import transport.java.command.Command;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommandTest {

    @Test
    @DisplayName("Тест базової імплементації Command")
    void testCommandInterface() {
        Command command = new Command() {
            @Override
            public String getDescription() {
                return "Test Command Description";
            }

            @Override
            public void execute(String args) {
                // Пуста реалізація для тесту
            }
        };

        assertNotNull(command);
        assertEquals("Test Command Description", command.getDescription());
        assertDoesNotThrow(() -> command.execute("test"));
    }

    @Test
    @DisplayName("Тестування мокованої команди")
    void testMockedCommand() {
        // Створюємо мок команди
        Command mockedCommand = mock(Command.class);

        // Налаштовуємо поведінку
        when(mockedCommand.getDescription()).thenReturn("Mocked Command Description");
        doNothing().when(mockedCommand).execute(anyString());

        // Тестуємо поведінку
        assertEquals("Mocked Command Description", mockedCommand.getDescription());
        assertDoesNotThrow(() -> mockedCommand.execute("test args"));

        // Можемо викликати з різними аргументами
        assertDoesNotThrow(() -> mockedCommand.execute(""));
        assertDoesNotThrow(() -> mockedCommand.execute("arg1 arg2"));

        // Перевіряємо виклики
        verify(mockedCommand, times(1)).getDescription();
        verify(mockedCommand, times(3)).execute(anyString());
        verify(mockedCommand).execute("test args");
        verify(mockedCommand).execute("");
        verify(mockedCommand).execute("arg1 arg2");
    }

    @Test
    @DisplayName("Тестування команди з винятком")
    void testCommandWithException() {
        Command mockedCommand = mock(Command.class);

        // Налаштовуємо виняток при виконанні
        doThrow(new RuntimeException("Test exception")).when(mockedCommand).execute("error");

        // Перевіряємо, що виняток кидається
        assertThrows(RuntimeException.class, () -> mockedCommand.execute("error"));

        // Перевіряємо, що для інших аргументів виняток не кидається
        doNothing().when(mockedCommand).execute("normal");
        assertDoesNotThrow(() -> mockedCommand.execute("normal"));

        verify(mockedCommand, times(1)).execute("error");
        verify(mockedCommand, times(1)).execute("normal");
    }
}