package test.java.transport;

import transport.Menu;
import transport.model.Train;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuTest {
    @Mock
    private Train train;

    private Menu menu;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        when(train.getTrainName()).thenReturn("Test Train");
        when(train.getClass().getSimpleName()).thenReturn("PassengerTrain");

        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    @DisplayName("Створення меню")
    void testMenuCreation() {
        menu = new Menu(train, "test.txt");
        assertNotNull(menu);
    }

    @Test
    @DisplayName("Запуск меню з командою exit")
    void testMenuRunWithExit() {
        runMenuWithInput("exit\n");

        String output = outputStream.toString();
        assertTrue(output.contains("Дякуємо за використання програми!"));
    }

    @Test
    @DisplayName("Перевірка виводу заголовка")
    void testMenuHeaderOutput() {
        runMenuWithInput("exit\n");

        String output = outputStream.toString();
        assertTrue(output.contains("СИСТЕМА УПРАВЛІННЯ ПОТЯГАМИ"));
        assertTrue(output.contains("Тип потяга: PassengerTrain"));
        assertTrue(output.contains("Назва потяга: Test Train"));
    }

    @Test
    @DisplayName("Обробка невідомої команди")
    void testUnknownCommand() {
        runMenuWithInput("unknown_command\nexit\n");

        String output = outputStream.toString();
        assertTrue(output.contains("Невідома команда: unknown_command"));
        assertTrue(output.contains("Введіть 'help' для списку доступних команд"));
    }

    @Test
    @DisplayName("Обробка порожнього вводу")
    void testEmptyInput() {
        assertDoesNotThrow(() -> runMenuWithInput("\n\nexit\n"));
    }

    @Test
    @DisplayName("Виклик команди help")
    void testHelpCommand() {
        runMenuWithInput("help\nexit\n");

        String output = outputStream.toString();
        assertTrue(output.contains("ДОСТУПНІ КОМАНДИ"));
        assertTrue(output.contains("help - Показати цю довідку"));
        assertTrue(output.contains("exit - Вийти з програми"));
    }

    @Test
    @DisplayName("Тестування реєстрації команд")
    void testCommandRegistration() throws Exception {
        createMenu();

        Field commandsField = Menu.class.getDeclaredField("commands");
        commandsField.setAccessible(true);
        Object commands = commandsField.get(menu);

        assertNotNull(commands);
    }

    @Test
    @DisplayName("Тестування виконання команди з помилкою")
    void testCommandExecutionWithError() {
        assertDoesNotThrow(() -> runMenuWithInput("save invalid_args\nexit\n"));
    }

    @Test
    @DisplayName("Тестування команди з аргументами")
    void testCommandWithArguments() {
        assertDoesNotThrow(() -> runMenuWithInput("add test_args\nexit\n"));
    }

    @Test
    @DisplayName("Тестування команди без аргументів")
    void testCommandWithoutArguments() {
        assertDoesNotThrow(() -> runMenuWithInput("show\nexit\n"));
    }

    @Test
    @DisplayName("Тестування методу showHelp через публічний метод")
    void testShowHelpIndirectly() {
        runMenuWithInput("help\nexit\n");

        String output = outputStream.toString();
        assertTrue(output.contains("ДОСТУПНІ КОМАНДИ"));
    }

    @Test
    @DisplayName("Тестування конструктора з різними параметрами")
    void testConstructorWithDifferentParameters() {
        Menu menu1 = new Menu(train, "file1.txt");
        Menu menu2 = new Menu(train, "file2.txt");

        assertNotNull(menu1);
        assertNotNull(menu2);
    }

    @Test
    @DisplayName("Тестування реєстрації конкретних команд")
    void testSpecificCommandsRegistered() throws Exception {
        createMenu();

        Field commandsField = Menu.class.getDeclaredField("commands");
        commandsField.setAccessible(true);
        @SuppressWarnings("unchecked")
        java.util.Map<String, Object> commands = (java.util.Map<String, Object>) commandsField.get(menu);

        assertTrue(commands.containsKey("add"), "Команда add має бути зареєстрована");
        assertTrue(commands.containsKey("remove"), "Команда remove має бути зареєстрована");
        assertTrue(commands.containsKey("show"), "Команда show має бути зареєстрована");
        assertTrue(commands.containsKey("save"), "Команда save має бути зареєстрована");
        assertTrue(commands.containsKey("load"), "Команда load має бути зареєстрована");
    }

    private void runMenuWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        createMenu();
        setPrivateScanner(menu, new Scanner(in));
        menu.run();
    }

    private void createMenu() {
        menu = new Menu(train, "test.txt");
    }

    private void setPrivateScanner(Menu menu, Scanner scanner) {
        try {
            Field scannerField = Menu.class.getDeclaredField("scanner");
            scannerField.setAccessible(true);
            scannerField.set(menu, scanner);
        } catch (Exception e) {
            fail("Не вдалось встановити scanner: " + e.getMessage());
        }
    }
}