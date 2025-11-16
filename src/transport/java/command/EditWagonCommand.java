package transport.java.command;

import transport.model.Train;
import transport.model.Wagon;
import transport.model.PassengerWagon;
import transport.model.WagonType;
import transport.model.ComfortLevel;
import java.util.List;
import java.util.Scanner;

/**
 * Команда для редагування вагона.
 */
public class EditWagonCommand implements Command {
    private final Train train;
    private final Scanner scanner;

    public EditWagonCommand(Train train, Scanner scanner) {
        this.train = train;
        this.scanner = scanner;
    }

    @Override
    public String getDescription() {
        return "edit <індекс> - Редагувати вагон за індексом";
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
            System.out.print("Введіть індекс вагону для редагування: ");
            index = Integer.parseInt(scanner.nextLine());
        }

        List<Wagon> wagons = train.getWagons();
        if (index < 0 || index >= wagons.size()) {
            System.out.println("Невірний індекс.");
            return;
        }

        Wagon w = wagons.get(index);

        // Для вантажних потягів - проста логіка редагування
        if (train instanceof transport.model.FreightTrain) {
            editCargoWagon(w);
        } else {
            // Для пасажирських потягів - повна логіка
            if (w instanceof PassengerWagon pw) {
                editPassengerWagon(pw);
            } else {
                editCargoWagon(w);
            }
        }

        System.out.println("Вагон оновлено.");
    }

    private void editPassengerWagon(PassengerWagon pw) {
        System.out.print("Нове число пасажирів (поточне " + pw.getPassengers() + "): ");
        pw.setPassengers(Integer.parseInt(scanner.nextLine()));

        System.out.print("Нова вага багажу (поточна " + pw.getBaggageWeight() + "): ");
        pw.setBaggageWeight(Double.parseDouble(scanner.nextLine()));

        System.out.println("Новий рівень комфорту:");
        for (ComfortLevel level : ComfortLevel.values())
            System.out.println("- " + level.name());
        System.out.print("Введіть: ");
        pw.setComfortLevel(ComfortLevel.valueOf(scanner.nextLine().trim().toUpperCase()));

        System.out.println("Новий тип вагону:");
        for (WagonType type : WagonType.values())
            System.out.println("- " + type.name());
        System.out.print("Введіть: ");
        pw.setWagonType(WagonType.valueOf(scanner.nextLine().trim().toUpperCase()));
    }

    private void editCargoWagon(Wagon w) {
        System.out.print("Нова вага вантажу (поточна " + w.getBaggageWeight() + "): ");
        w.setBaggageWeight(Double.parseDouble(scanner.nextLine()));
    }
}