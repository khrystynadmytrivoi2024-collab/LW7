package transport.java.command;

import transport.model.Train;
import transport.model.FreightTrain;
import transport.model.Wagon;

/**
 * Команда для виведення статистики потяга.
 */
public class StatisticsCommand implements Command {
    private final Train train;

    public StatisticsCommand(Train train) {
        this.train = train;
    }

    @Override
    public String getDescription() {
        return "stats - Показати статистику потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println("=== Статистика ===");
        System.out.println("Загальна кількість пасажирів: " + train.totalPassengers());
        System.out.println("Загальна вага багажу: " + train.totalBaggage());
        System.out.printf("Середня кількість пасажирів: %.2f%n", train.averagePassengers());

        Wagon mostLoaded = train.getMostLoaded();
        if (mostLoaded != null)
            System.out.println("Найзавантаженіший вагон: " + mostLoaded);

        Wagon mostComfortable = train.getMostComfortable();
        if (mostComfortable != null)
            System.out.println("Найкомфортніший вагон: " + mostComfortable);

        if (train instanceof FreightTrain ft) {
            System.out.println("Загальний тоннаж вантажу: " + ft.getTotalCargo() + " кг");
        }
    }
}