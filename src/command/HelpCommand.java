package command;

import manager.CollectionManager;

import java.util.Map;

/**
 * Displays help for all commands.
 */
public class HelpCommand implements Command {
    private final Map<String, Command> commands;

    public HelpCommand(Map<String, Command> commands) {
        this.commands = commands;
    }


    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getDescription() {
        return "Displays help information for all commands.";
    }

    @Override
    public void execute(CollectionManager manager) {
        System.out.println("Available commands:");
        for (Command cmd : commands.values()) {
            System.out.printf("  %-20s - %s%n", cmd.getName(), cmd.getDescription());
        }
    }
}
