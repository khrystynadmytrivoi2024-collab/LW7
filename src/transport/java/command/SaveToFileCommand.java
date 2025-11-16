package transport.java.command;

import transport.model.Train;
import transport.service.FileManager;

/**
 * Команда для збереження потяга у файл.
 */
public class SaveToFileCommand implements Command {
    private final Train train;
    private final String filename;

    public SaveToFileCommand(Train train, String filename) {
        this.train = train;
        this.filename = filename;
    }

    @Override
    public String getDescription() {
        return "save - Зберегти потяг у файл";
    }

    @Override
    public void execute(String args) {
        FileManager.saveTrainToFile(train, filename);
    }
}