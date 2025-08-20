package command;

import io.CSVHandler;
import manager.CollectionManager;

/**
 * Saves the collection to the CSV file.
 */
public class SaveCommand implements Command {
    private final String fileName;

    public SaveCommand(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String getName() {
        return "save";
    }

    @Override
    public String getDescription() {
        return "Saves the collection to the file.";
    }

    @Override
    public void execute(CollectionManager manager) {
        CSVHandler.saveToCSV(fileName, manager);
    }
}
