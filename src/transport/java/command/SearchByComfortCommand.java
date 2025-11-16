package transport.java.command;

import transport.model.Train;
import transport.model.ComfortLevel;
import transport.model.Wagon;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для пошуку вагонів за рівнем комфорту.
 */
public class SearchByComfortCommand implements Command {
    private final Train train;
    private final Scanner scanner;

    public SearchByComfortCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "search_comfort <рівень> - Пошук вагонів за рівнем комфорту";
    }

    @Override
    public void execute(String args) {
        ComfortLevel comfort;

        if (args != null && !args.trim().isEmpty()) {
            try {
                comfort = ComfortLevel.valueOf(args.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: некоректний рівень комфорту");
                return;
            }
        } else {
            System.out.println("Введіть рівень комфорту для пошуку:");
            for (ComfortLevel c : ComfortLevel.values())
                System.out.println("- " + c.name());
            System.out.print("Введіть: ");
            comfort = ComfortLevel.valueOf(scanner.nextLine().trim().toUpperCase());
        }

        List<Wagon> results = train.searchByComfort(comfort);
        if (results.isEmpty()) {
            System.out.println("Вагони не знайдено.");
        } else {
            results.forEach(System.out::println);
        }
    }
}