package command;

import manager.CollectionManager;
import model.LabWork;

import java.util.Collections;
import java.util.LinkedList;

/**
 * Prints the collection in descending order.
 */
public class PrintDescendingCommand implements Command {
    @Override
    public String getName() {
        return "print_descending";
    }

    @Override
    public String getDescription() {
        return "Displays the collection in descending order.";
    }

    @Override
    public void execute(CollectionManager manager) {
        LinkedList<LabWork> reversed = new LinkedList<>(manager.getAll());
        reversed.sort(Collections.reverseOrder());
        reversed.forEach(System.out::println);
    }
}
