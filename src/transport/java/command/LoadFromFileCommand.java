package transport.java.command;

import transport.model.Train;
import transport.service.FileManager;

/**
 * Команда для завантаження потяга з файлу.
 */
public class LoadFromFileCommand implements Command {
    private final String filename;
    private Train currentTrain;

    public LoadFromFileCommand(String filename, Train currentTrain) {
        this.filename = filename;
        this.currentTrain = currentTrain;
    }

    @Override
    public String getDescription() {
        return "load - Завантажити потяг з файлу";
    }

    @Override
    public void execute(String args) {
        Train loadedTrain = FileManager.loadTrainFromFile(filename, currentTrain.getTrainName());
        // Оновлюємо посилання на потяг
        this.currentTrain = loadedTrain;
        System.out.println("Потяг завантажено з файлу.");
    }

    public Train getCurrentTrain() {
        return currentTrain;
    }
}