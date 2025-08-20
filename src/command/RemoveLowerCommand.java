package command;

import manager.CollectionManager;
import model.LabWork;

import java.util.Scanner;

/**
 * Removes all LabWork elements smaller than the given one.
 */
public class RemoveLowerCommand implements Command {
    private final Scanner scanner;

    public RemoveLowerCommand(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "remove_lower";
    }

    @Override
    public String getDescription() {
        return "Removes all LabWorks smaller than the given one.";
    }

    @Override
    public void execute(CollectionManager manager) {
        AddCommand addCommand = new AddCommand(scanner);
        LabWork ref = addCommand.promptLabWorkWithoutID();

        int before = manager.size();
        manager.getAll().removeIf(work -> work.compareTo(ref) < 0);
        int removed = before - manager.size();

        System.out.println("Removed " + removed + " LabWork(s) that were smaller ✅");
    }
}
