package transport;

import transport.model.*;
import java.util.Scanner;

/**
 * Головний клас програми для управління поїздами.
 * Використовує патерн "Команда" для обробки дій користувача.
 */
public class Main {
    private static final String FILE_NAME = "train_data.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛІННЯ ПОТЯГАМИ ===");

        // Вибір типу потяга
        Train train = selectTrainType();

        // Ініціалізація тестовими даними
        initializeWithSampleData(train);

        // Створення та запуск меню
        Menu menu = new Menu(train, FILE_NAME);
        menu.run();

        scanner.close();
    }

    /**
     * Допоміжний метод для вибору типу потяга.
     */
    private static Train selectTrainType() {
        System.out.println("Оберіть тип потяга:");
        System.out.println("1 - Пасажирський потяг");
        System.out.println("2 - Вантажний потяг");
        System.out.println("3 - Високошвидкісний потяг");
        System.out.print("Ваш вибір: ");

        int choice = Integer.parseInt(scanner.nextLine());

        System.out.print("Введіть назву потяга: ");
        String trainName = scanner.nextLine();

        return switch (choice) {
            case 2 -> new FreightTrain(trainName);
            case 3 -> new HighSpeedTrain(trainName);
            default -> new PassengerTrain(trainName);
        };
    }

    /**
     * Ініціалізація потяга тестовими даними
     */
    private static void initializeWithSampleData(Train train) {
        System.out.println("Ініціалізація тестовими даними...");

        if (train instanceof FreightTrain) {
            // Тестові дані для вантажного потяга
            train.addWagon(new FreightWagon(15000, "Вугілля"));
            train.addWagon(new FreightWagon(20000, "Метал"));
            train.addWagon(new FreightWagon(18000, "Зерно"));
            System.out.println("Додано 3 вантажних вагони");
        } else if (train instanceof HighSpeedTrain) {
            // Тестові дані для високошвидкісного потяга (тільки високий комфорт)
            train.addWagon(new PassengerWagon(WagonType.BUSINESS, 24, 1000, ComfortLevel.HIGH));
            train.addWagon(new PassengerWagon(WagonType.LUX, 18, 800, ComfortLevel.LUXURY));
            train.addWagon(new PassengerWagon(WagonType.BUSINESS, 20, 900, ComfortLevel.HIGH));
            System.out.println("Додано 3 висококомфортних вагони");
        } else {
            // Тестові дані для звичайного пасажирського потяга
            train.addWagon(new PassengerWagon(WagonType.KUPE, 36, 1200, ComfortLevel.MEDIUM));
            train.addWagon(new PassengerWagon(WagonType.PLATSKART, 54, 1800, ComfortLevel.LOW));
            train.addWagon(new PassengerWagon(WagonType.LUX, 18, 800, ComfortLevel.HIGH));
            train.addWagon(new PassengerWagon(WagonType.BUSINESS, 24, 1000, ComfortLevel.LUXURY));
            System.out.println("Додано 4 пасажирських вагони");
        }
    }
}