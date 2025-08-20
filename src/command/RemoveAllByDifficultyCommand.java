package command;

import manager.CollectionManager;
import manager.InputHelper;
import model.Difficulty;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Removes all LabWorks with a matching difficulty.
 */
public class RemoveAllByDifficultyCommand implements Command {
    private final Scanner scanner;

    public RemoveAllByDifficultyCommand(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "remove_all_by_difficulty";
    }

    @Override
    public String getDescription() {
        return "Removes all LabWorks with the given difficulty.";
    }

    @Override
    public void execute(CollectionManager manager) {
        try {
            //System.out.println("Enter difficulty: " + java.util.Arrays.toString(Difficulty.values()));
            //Difficulty difficulty = Difficulty.valueOf(scanner.nextLine());

            InputHelper input = new InputHelper(scanner);
            System.out.println("Choose difficulty: " + Arrays.toString(Difficulty.values()));
            Difficulty difficulty = Difficulty.valueOf(input.promptString("> ", false));


            long before = manager.size();
            manager.getAll().removeIf(lw -> lw.getDifficulty() == difficulty);
            long after = manager.size();

            System.out.println("Removed " + (before - after) + " LabWorks ✅");

        } catch (Exception e) {
            System.out.println(" Invalid difficulty input.");
        }
    }
}
