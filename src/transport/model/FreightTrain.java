package transport.model;

/**
 * Клас FreightTrain представляє вантажний потяг.
 */
public class FreightTrain extends Train {
    private double totalCargo = 0.0;

    public FreightTrain(String trainName) {
        super(trainName);
    }

    @Override
    public boolean addWagon(Wagon wagon) {
        if (wagon instanceof FreightWagon) {
            boolean added = super.addWagon(wagon);
            if (added) {
                totalCargo += wagon.getBaggageWeight();
                System.out.println("Вантажний вагон успішно додано.");
            }
            return added;
        } else {
            System.out.println("Вантажний потяг не може мати пасажирські вагони.");
            return false;
        }
    }

    @Override
    public void removeWagon(int index) {
        if (index >= 0 && index < getWagons().size()) {
            Wagon removedWagon = getWagons().get(index);
            if (removedWagon instanceof FreightWagon) {
                totalCargo -= removedWagon.getBaggageWeight();
            }
            super.removeWagon(index);
        }
    }

    public double getTotalCargo() {
        return totalCargo;
    }
}