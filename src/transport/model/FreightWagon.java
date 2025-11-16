package transport.model;

/**
 * Клас для вантажних вагонів
 */
public class FreightWagon extends Wagon {
    private String cargoType;

    public FreightWagon(double baggageWeight, String cargoType) {
        super(0, baggageWeight, ComfortLevel.LOW);
        this.cargoType = cargoType;
    }

    public String getCargoType() {
        return cargoType;
    }

    public void setCargoType(String cargoType) {
        this.cargoType = cargoType;
    }

    @Override
    public String toString() {
        return String.format("FreightWagon { cargo=%.1fkg, type=%s }",
                getBaggageWeight(), cargoType);
    }
}