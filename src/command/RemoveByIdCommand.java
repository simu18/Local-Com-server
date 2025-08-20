package command;

import manager.CollectionManager;
import model.LabWork;

import java.util.Scanner;

/**
 * Removes a LabWork from the collection by its ID.
 */
public class RemoveByIdCommand implements Command {
    private final Scanner scanner;

    public RemoveByIdCommand(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "remove_by_id";
    }

    @Override
    public String getDescription() {
        return "Removes the LabWork with the specified ID.";
    }

    @Override
    public void execute(CollectionManager manager) {
        try {
            System.out.print("Enter ID to remove: ");
            long id = Long.parseLong(scanner.nextLine());

            LabWork target = manager.getById(id);
            if (target != null) {
                manager.removeById(id);
                System.out.println("LabWork with ID " + id + " removed ✅");
            } else {
                System.out.println("No LabWork found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("❌ Invalid ID input.");
        }
    }
}
