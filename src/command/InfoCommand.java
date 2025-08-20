package command;

import manager.CollectionManager;


public class InfoCommand implements Command {
    @Override
    public String getName() {
        return "info";
    }

    @Override
    public String getDescription() {
        return "Displays collection type, initialization time, and number of elements.";
    }

    @Override
    public void execute(CollectionManager manager) {
        System.out.println("Collection type: " + manager.getAll().getClass().getName());
        System.out.println("Initialization time: " + manager.getInitTime());
        System.out.println("Number of elements: " + manager.size());
    }
}
