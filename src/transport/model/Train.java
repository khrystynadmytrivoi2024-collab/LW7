package transport.model;

import java.util.*;
import java.util.stream.Collectors;

public class Train {
    protected final String trainName;
    protected final List<Wagon> wagons = new ArrayList<>();

    public Train(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainName() { return trainName; }

    public boolean addWagon(Wagon wagon) {
        return wagons.add(wagon);
    }

    public void removeWagon(int index) {
        if (index >= 0 && index < wagons.size()) {
            wagons.remove(index);
        }
    }

    public List<Wagon> getWagons() { return new ArrayList<>(wagons); }

    public int totalPassengers() {
        return wagons.stream().mapToInt(Wagon::getPassengers).sum();
    }

    public double totalBaggage() {
        return wagons.stream().mapToDouble(Wagon::getBaggageWeight).sum();
    }

    public double averagePassengers() {
        return wagons.isEmpty() ? 0.0 : (double) totalPassengers() / wagons.size();
    }

    public Wagon getMostLoaded() {
        return wagons.stream()
                .max(Comparator.comparingInt(Wagon::getPassengers))
                .orElse(null);
    }

    public Wagon getMostComfortable() {
        return wagons.stream()
                .max(Comparator.comparingInt(w -> w.getComfortLevel().ordinal()))
                .orElse(null);
    }

    public List<Wagon> searchByComfort(ComfortLevel level) {
        return wagons.stream()
                .filter(w -> w.getComfortLevel() == level)
                .collect(Collectors.toList());
    }

    public List<Wagon> searchByMinBaggage(double minWeight) {
        return wagons.stream()
                .filter(w -> w.getBaggageWeight() >= minWeight)
                .collect(Collectors.toList());
    }

    public List<Wagon> findByPassengerRange(int min, int max) {
        return wagons.stream()
                .filter(w -> w.getPassengers() >= min && w.getPassengers() <= max)
                .collect(Collectors.toList());
    }

    public void sortByComfort() {
        wagons.sort(Comparator.comparingInt(w -> w.getComfortLevel().ordinal()));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Train: " + trainName + "\n");
        for (int i = 0; i < wagons.size(); i++) {
            sb.append(String.format("[%d] %s%n", i, wagons.get(i)));
        }
        return sb.toString();
    }
}