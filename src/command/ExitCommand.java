package command;

import manager.CollectionManager;

/**
 * Exits the program without saving.
 */
public class ExitCommand implements Command {
    @Override
    public String getName() {
        return "exit";
    }

    @Override
    public String getDescription() {
        return "Exits the program without saving.";
    }

    @Override
    public void execute(CollectionManager manager) {
        System.out.println("Goodbye! Exiting...");
        System.exit(0); // Exit immediately
    }
}
