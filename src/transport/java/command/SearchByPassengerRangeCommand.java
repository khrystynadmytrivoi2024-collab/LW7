package transport.java.command;

import transport.model.Train;
import transport.model.Wagon;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для пошуку вагонів за діапазоном пасажирів.
 */
public class SearchByPassengerRangeCommand implements Command {
    private final Train train;
    private final Scanner scanner;

    public SearchByPassengerRangeCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "search_passengers <мін> <макс> - Пошук вагонів за діапазоном пасажирів";
    }

    @Override
    public void execute(String args) {
        int min, max;

        if (args != null && !args.trim().isEmpty()) {
            try {
                String[] params = args.split(" ");
                if (params.length != 2) {
                    System.out.println("Використання: search_passengers <мін> <макс>");
                    return;
                }
                min = Integer.parseInt(params[0]);
                max = Integer.parseInt(params[1]);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: параметри мають бути числами");
                return;
            }
        } else {
            System.out.print("Мінімум пасажирів: ");
            min = Integer.parseInt(scanner.nextLine());
            System.out.print("Максимум пасажирів: ");
            max = Integer.parseInt(scanner.nextLine());
        }

        List<Wagon> results = train.findByPassengerRange(min, max);
        if (results.isEmpty()) {
            System.out.println("Вагони не знайдено.");
        } else {
            results.forEach(System.out::println);
        }
    }
}