package command;

import manager.CollectionManager;
import model.LabWork;

import java.util.Comparator;

/**
 * Prints author names in ascending order.
 */
public class PrintFieldAscendingAuthorCommand implements Command {
    @Override
    public String getName() {
        return "print_field_ascending_author";
    }

    @Override
    public String getDescription() {
        return "Prints all authors in ascending order.";
    }

    @Override
    public void execute(CollectionManager manager) {
        manager.getAll().stream()
                .map(lw -> lw.getAuthor().toString())
                .sorted()
                .forEach(System.out::println);
    }
}
