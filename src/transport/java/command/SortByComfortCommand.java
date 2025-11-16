package transport.java.command;

import transport.model.Train;

/**
 * Команда для сортування вагонів за комфортом.
 */
public class SortByComfortCommand implements Command {
    private final Train train;

    public SortByComfortCommand(Train train) {
        this.train = train;
    }

    @Override
    public String getDescription() {
        return "sort - Відсортувати вагони за комфортом";
    }

    @Override
    public void execute(String args) {
        train.sortByComfort();
        System.out.println("Вагони відсортовано за комфортом:");
        System.out.println(train);
    }
}