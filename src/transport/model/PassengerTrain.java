package transport.model;

/**
 * Клас PassengerTrain представляє пасажирський потяг.
 * Використовує успадкування від Train.
 * Можна додавати лише пасажирські вагони (PassengerWagon).
 */
public class PassengerTrain extends Train {

    /**
     * Конструктор PassengerTrain.
     *
     * @param trainName Назва потяга
     */
    public PassengerTrain(String trainName) {
        super(trainName);
    }

    /**
     * Додає вагон до потяга.
     * Дозволяє додавати лише пасажирські вагони.
     *
     * @param wagon Об'єкт вагону
     * @return true, якщо вагон додано, false — якщо не додано
     */
    @Override
    public boolean addWagon(Wagon wagon) {
        if (wagon instanceof PassengerWagon) {
            super.addWagon(wagon);
            System.out.println("Вагон успішно додано.");
            return true;
        } else {
            System.out.println("Можна додавати тільки пасажирські вагони.");
            return false;
        }
    }
}