package command;

import manager.CollectionManager;

import java.util.LinkedList;

/**
 * Displays the last 8 commands used (without arguments).
 */
public class HistoryCommand implements Command {
    private final LinkedList<String> history;

    public HistoryCommand(LinkedList<String> history) {
        this.history = history;
    }

    @Override
    public String getName() {
        return "history";
    }

    @Override
    public String getDescription() {
        return "Shows the last 8 commands used.";
    }

    @Override
    public void execute(CollectionManager manager) {
        if (history.isEmpty()) {
            System.out.println("No command history available.");
            return;
        }

        System.out.println("Last commands:");
        history.forEach(System.out::println);
    }
}
