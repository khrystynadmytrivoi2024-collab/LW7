package transport.java.command;

import transport.model.Train;
import java.util.Scanner;

/**
 * Команда для видалення вагона з потяга.
 */
public class RemoveWagonCommand implements Command {
    private final Train train;
    private final Scanner scanner;

    public RemoveWagonCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "remove <індекс> - Видалити вагон за індексом";
    }

    @Override
    public void execute(String args) {
        int index;

        if (args != null && !args.trim().isEmpty()) {
            try {
                index = Integer.parseInt(args.trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: індекс має бути числом");
                return;
            }
        } else {
            System.out.println(train);
            System.out.print("Введіть індекс вагону для видалення: ");
            index = Integer.parseInt(scanner.nextLine());
        }

        train.removeWagon(index);
        System.out.println("Вагон видалено (якщо індекс коректний).");
    }
}