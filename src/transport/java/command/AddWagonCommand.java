package transport.java.command;

import transport.model.*;
import java.util.Scanner;

/**
 * Команда для додавання вагона до потяга.
 */
public class AddWagonCommand implements Command {
    private final Train train;
    private final Scanner scanner;

    public AddWagonCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "add - Додати вагон до потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println("Додавання вагону");

        if (train instanceof FreightTrain) {
            addFreightWagonInteractive();
        } else {
            addPassengerWagonInteractive();
        }
    }

    private void addFreightWagonInteractive() {
        System.out.print("Вага вантажу (кг): ");
        double cargoWeight = Double.parseDouble(scanner.nextLine());

        System.out.print("Тип вантажу: ");
        String cargoType = scanner.nextLine();

        FreightWagon wagon = new FreightWagon(cargoWeight, cargoType);
        boolean added = train.addWagon(wagon);

        if (added) {
            System.out.println("Вантажний вагон успішно додано.");
        } else {
            System.out.println("Не вдалося додати вантажний вагон.");
        }
    }

    private void addPassengerWagonInteractive() {
        try {
            System.out.println("Оберіть тип вагону:");
            for (WagonType type : WagonType.values()) {
                System.out.println("- " + type.name());
            }
            System.out.print("Введіть тип: ");
            WagonType type = WagonType.valueOf(scanner.nextLine().trim().toUpperCase());

            System.out.print("Кількість пасажирів: ");
            int passengers = Integer.parseInt(scanner.nextLine());

            System.out.print("Вага багажу (кг): ");
            double baggage = Double.parseDouble(scanner.nextLine());

            System.out.println("Рівень комфорту:");
            for (ComfortLevel level : ComfortLevel.values()) {
                System.out.println("- " + level.name());
            }
            System.out.print("Введіть рівень: ");
            ComfortLevel comfort = ComfortLevel.valueOf(scanner.nextLine().trim().toUpperCase());

            PassengerWagon wagon = new PassengerWagon(type, passengers, baggage, comfort);
            boolean added = train.addWagon(wagon);

            if (added) {
                System.out.println("Вагон успішно додано.");
            } else {
                System.out.println("Вагон не додано через порушення правил потяга.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: некоректні дані. Спробуйте ще раз.");
        }
    }
}