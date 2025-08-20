package command;

import manager.CollectionManager;
import model.LabWork;

import java.util.Scanner;

/**
 * Updates a LabWork by its ID.
 */
public class UpdateCommand implements Command {
    private final Scanner scanner;

    public UpdateCommand(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "update";
    }

    @Override
    public String getDescription() {
        return "Updates an existing LabWork by ID.";
    }

    @Override
    public void execute(CollectionManager manager) {
        try {
            System.out.print("Enter the ID of the LabWork to update: ");
            long id = Long.parseLong(scanner.nextLine());

            LabWork existing = manager.getById(id);
            if (existing == null) {
                System.out.println("No LabWork found with ID: " + id);
                return;
            }

            System.out.println("Enter new data for LabWork (you’ll be asked field-by-field):");

            //AddCommand addCommand = new AddCommand(scanner); // reuse input logic
            //LabWork newLabWork = addCommand.promptLabWorkWithoutID();

            LabWork newLabWork = new AddCommand(scanner).promptLabWorkWithoutID();


            // Preserve original ID and creation date
            LabWork updated = new LabWork(
                    existing.getId(),
                    newLabWork.getName(),
                    newLabWork.getCoordinates(),
                    existing.getCreationDate(),
                    newLabWork.getMinimalPoint(),
                    newLabWork.getAveragePoint(),
                    newLabWork.getDifficulty(),
                    newLabWork.getAuthor()
            );

            manager.updateById(id, updated);
            System.out.println("LabWork updated ✅");

        } catch (Exception e) {
            System.out.println("❌ Error updating LabWork. Try again.");
        }
    }
}
