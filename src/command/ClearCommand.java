package command;

import manager.CollectionManager;

/**
 * Clears the entire collection.
 */
public class ClearCommand implements Command {
    @Override
    public String getName() {
        return "clear";
    }

    @Override
    public String getDescription() {
        return "Clears the entire collection.";
    }

    @Override
    public void execute(CollectionManager manager) {
        manager.clear();
        System.out.println("Collection cleared ✅");
    }
}
