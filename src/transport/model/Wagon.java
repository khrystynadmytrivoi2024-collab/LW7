package transport.model;

/**
 * Абстрактний клас Wagon представляє базовий вагон.
 * Містить:
 * - кількість пасажирів
 * - вагу багажу
 * - рівень комфорту
 */
public abstract class Wagon {
    private int passengers;
    private double baggageWeight;
    private ComfortLevel comfortLevel;

    public Wagon(int passengers, double baggageWeight, ComfortLevel comfortLevel) {
        this.passengers = passengers;
        this.baggageWeight = baggageWeight;
        this.comfortLevel = comfortLevel;
    }

    public int getPassengers() { return passengers; }
    public double getBaggageWeight() { return baggageWeight; }
    public ComfortLevel getComfortLevel() { return comfortLevel; }

    public void setPassengers(int passengers) { this.passengers = passengers; }
    public void setBaggageWeight(double baggageWeight) { this.baggageWeight = baggageWeight; }
    public void setComfortLevel(ComfortLevel comfortLevel) { this.comfortLevel = comfortLevel; }

    @Override
    public String toString() {
        return String.format("%s | Passengers: %d | Baggage: %.1f kg | Comfort: %s",
                this.getClass().getSimpleName(), passengers, baggageWeight, comfortLevel);
    }
}