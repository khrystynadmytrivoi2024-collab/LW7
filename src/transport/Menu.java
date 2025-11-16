package transport;

import transport.java.command.*;
import transport.model.Train;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Клас меню для управління командами.
 * Реалізує патерн "Команда" для обробки дій користувача.
 */
public class Menu {
    private final Map<String, Command> commands = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);
    private final Train train;
    private final String filename;

    public Menu(Train train, String filename) {
        this.train = train;
        this.filename = filename;
        registerCommands();
    }

    /**
     * Реєструє всі доступні команди.
     */
    private void registerCommands() {
        // Реєстрація всіх команд
        commands.put("add", new AddWagonCommand(train, scanner));
        commands.put("remove", new RemoveWagonCommand(train, scanner));
        commands.put("edit", new EditWagonCommand(train, scanner));
        commands.put("show", new ShowTrainCommand(train));
        commands.put("stats", new StatisticsCommand(train));
        commands.put("sort", new SortByComfortCommand(train));
        commands.put("search_passengers", new SearchByPassengerRangeCommand(train, scanner));
        commands.put("search_comfort", new SearchByComfortCommand(train, scanner));
        commands.put("search_baggage", new SearchByMinBaggageCommand(train, scanner));
        commands.put("save", new SaveToFileCommand(train, filename));
        commands.put("load", new LoadFromFileCommand(filename, train));
    }

    /**
     * Виводить довідку по всіх доступних командах.
     */
    private void showHelp() {
        System.out.println("\n=== ДОСТУПНІ КОМАНДИ ===");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.println(entry.getValue().getDescription());
        }
        System.out.println("help - Показати цю довідку");
        System.out.println("exit - Вийти з програми");
        System.out.println("========================\n");
    }

    /**
     * Запускає головний цикл меню.
     */
    public void run() {
        System.out.println("=== СИСТЕМА УПРАВЛІННЯ ПОТЯГАМИ ===");
        System.out.println("Тип потяга: " + train.getClass().getSimpleName());
        System.out.println("Назва потяга: " + train.getTrainName());
        showHelp();

        boolean running = true;
        while (running) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            // Розділяємо команду та параметри
            String[] parts = input.split(" ", 2);
            String commandKey = parts[0];
            String commandArgs = parts.length > 1 ? parts[1] : "";

            // Обробка вбудованих команд (без інтерфейсу)
            if (commandKey.equalsIgnoreCase("exit")) {
                running = false;
                System.out.println("Дякуємо за використання програми!");
            } else if (commandKey.equalsIgnoreCase("help")) {
                showHelp();
            } else {
                // Обробка команд через інтерфейс
                Command command = commands.get(commandKey);
                if (command != null) {
                    try {
                        command.execute(commandArgs);
                    } catch (Exception e) {
                        System.out.println("Помилка виконання команди: " + e.getMessage());
                    }
                } else {
                    System.out.println("Невідома команда: " + commandKey);
                    System.out.println("Введіть 'help' для списку доступних команд.");
                }
            }
        }
    }
}