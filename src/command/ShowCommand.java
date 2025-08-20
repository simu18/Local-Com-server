package command;

import manager.CollectionManager;

/**
 * Shows all elements in the collection.
 */
public class ShowCommand implements Command {
    @Override
    public String getName() {
        return "show";
    }

    @Override
    public String getDescription() {
        return "Displays all elements in the collection.";
    }

    @Override
    public void execute(CollectionManager manager) {
        if (manager.getAll().isEmpty()) {
            System.out.println("Collection is empty.");
        } else {
            manager.getAll().forEach(System.out::println);
        }
    }
}
