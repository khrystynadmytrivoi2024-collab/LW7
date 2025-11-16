package transport.java.command;

import transport.model.Train;

/**
 * Команда для показу всіх вагонів потяга.
 */
public class ShowTrainCommand implements Command {
    private final Train train;

    public ShowTrainCommand(Train train) {
        this.train = train;
    }

    @Override
    public String getDescription() {
        return "show - Показати всі вагони потяга";
    }

    @Override
    public void execute(String args) {
        System.out.println(train);
    }
}