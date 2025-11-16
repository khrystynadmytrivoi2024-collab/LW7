package transport.java.command;

import transport.model.Train;
import transport.model.Wagon;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для пошуку вагонів за мінімальною вагою багажу.
 */
public class SearchByMinBaggageCommand implements Command {
    private final Train train;
    private final Scanner scanner;

    public SearchByMinBaggageCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "search_baggage <мінімум> - Пошук вагонів за мінімальною вагою багажу";
    }

    @Override
    public void execute(String args) {
        double min;

        if (args != null && !args.trim().isEmpty()) {
            try {
                min = Double.parseDouble(args.trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: параметр має бути числом");
                return;
            }
        } else {
            System.out.print("Мінімальна вага багажу: ");
            min = Double.parseDouble(scanner.nextLine());
        }

        List<Wagon> results = train.searchByMinBaggage(min);
        if (results.isEmpty()) {
            System.out.println("Вагони не знайдено.");
        } else {
            results.forEach(System.out::println);
        }
    }
}