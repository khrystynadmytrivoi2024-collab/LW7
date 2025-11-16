package transport.model;

/**
 * Клас PassengerWagon представляє пасажирський вагон.
 * Успадковується від абстрактного класу Wagon.
 * Містить додатковий атрибут типу вагону (WagonType).
 */
public class PassengerWagon extends Wagon {

    /** Тип пасажирського вагону */
    private WagonType wagonType;

    /**
     * Конструктор пасажирського вагону.
     * @param wagonType тип вагону (KUPE, PLATSKART, LUX, BUSINESS)
     * @param passengers кількість пасажирів у вагоні
     * @param baggageWeight вага багажу у кілограмах
     * @param comfortLevel рівень комфорту (LOW, MEDIUM, HIGH, LUXURY)
     */
    public PassengerWagon(WagonType wagonType, int passengers, double baggageWeight, ComfortLevel comfortLevel) {
        super(passengers, baggageWeight, comfortLevel);
        this.wagonType = wagonType;
    }

    /**
     * Повертає тип пасажирського вагону
     * @return тип вагону
     */
    public WagonType getWagonType() {
        return wagonType;
    }

    /**
     * Встановлює тип пасажирського вагону
     * @param wagonType тип вагону
     */
    public void setWagonType(WagonType wagonType) {
        this.wagonType = wagonType;
    }

    /**
     * Повертає строкове представлення пасажирського вагону
     * @return інформація про вагон у форматі:
     * PassengerWagon { type=..., passengers=..., baggage=..., comfort=... }
     */
    @Override
    public String toString() {
        return String.format(
                "PassengerWagon { type=%s, passengers=%d, baggage=%.1fkg, comfort=%s }",
                wagonType, getPassengers(), getBaggageWeight(), getComfortLevel()
        );
    }
}