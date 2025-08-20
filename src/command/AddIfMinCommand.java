package command;

import manager.CollectionManager;
import model.LabWork;

import java.util.Scanner;

/**
 * Adds a LabWork only if it's smaller than the smallest in the collection.
 */
public class AddIfMinCommand implements Command {
    private final Scanner scanner;

    public AddIfMinCommand(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "add_if_min";
    }

    @Override
    public String getDescription() {
        return "Adds a new LabWork if it's smaller than the smallest.";
    }

    @Override
    public void execute(CollectionManager manager) {
        AddCommand addCommand = new AddCommand(scanner);
        LabWork newWork = addCommand.promptLabWorkWithoutID();

        if (manager.getAll().isEmpty() || newWork.compareTo(manager.getAll().getFirst()) < 0) {
            newWork = new LabWork(
                    System.currentTimeMillis() % 100000,
                    newWork.getName(),
                    newWork.getCoordinates(),
                    java.time.LocalDate.now(),
                    newWork.getMinimalPoint(),
                    newWork.getAveragePoint(),
                    newWork.getDifficulty(),
                    newWork.getAuthor()
            );
            manager.addLabWork(newWork);
            System.out.println("LabWork added (it was smaller than the current min) ✅");
        } else {
            System.out.println("LabWork NOT added — it's not smaller than the current minimum ❌");
        }
    }
}
