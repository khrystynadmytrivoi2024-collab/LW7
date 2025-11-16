package transport.model;

/**
 * Клас HighSpeedTrain представляє високошвидкісний пасажирський потяг.
 * Використовує успадкування від PassengerTrain.
 * Обмежує максимальну кількість вагонів і мінімальний рівень комфорту.
 */
public class HighSpeedTrain extends PassengerTrain {
    private static final ComfortLevel MIN_COMFORT = ComfortLevel.HIGH; // Мінімальний комфорт
    private static final int MAX_WAGONS = 5; // Максимальна кількість вагонів

    /**
     * Конструктор HighSpeedTrain.
     *
     * @param trainName Назва потяга
     */
    public HighSpeedTrain(String trainName) {
        super(trainName);
    }

    /**
     * Додає вагон до високошвидкісного потяга.
     * Перевіряє обмеження: лише пасажирські вагони, комфорт HIGH або вище,
     * максимальна кількість вагонів.
     *
     * @param wagon Об'єкт вагону
     * @return true, якщо вагон додано, false — якщо не додано
     */
    @Override
    public boolean addWagon(Wagon wagon) {
        if (!(wagon instanceof PassengerWagon)) {
            System.out.println("Високошвидкісний потяг може мати лише пасажирські вагони.");
            return false;
        }

        if (wagon.getComfortLevel().ordinal() < MIN_COMFORT.ordinal()) {
            System.out.println("Високошвидкісний потяг допускає лише вагони з комфортом HIGH або вище.");
            return false;
        }

        if (getWagons().size() >= MAX_WAGONS) {
            System.out.println("Досягнуто максимальну кількість вагонів для високошвидкісного потяга (" + MAX_WAGONS + ").");
            return false;
        }

        super.addWagon(wagon);
        return true;
    }
}