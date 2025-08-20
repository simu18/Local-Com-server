package manager;

import command.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.LinkedList;

/**
 * Provides a reusable registry of all available commands.
 */
public class CommandRegistry {
    public static Map<String, Command> getCommands(Scanner scanner, String fileName, LinkedList<String> history)
    {
        Map<String, Command> commands = new HashMap<>();

        commands.put("help", new HelpCommand(commands));
        commands.put("info", new InfoCommand());
        commands.put("show", new ShowCommand());
        commands.put("add", new AddCommand(scanner));
        commands.put("update", new UpdateCommand(scanner));
        commands.put("remove_by_id", new RemoveByIdCommand(scanner));
        commands.put("clear", new ClearCommand());
        commands.put("save", new SaveCommand(fileName));
        commands.put("execute_script", new ExecuteScriptCommand(scanner, history));
        commands.put("exit", new ExitCommand());
        commands.put("add_if_min", new AddIfMinCommand(scanner));
        commands.put("remove_lower", new RemoveLowerCommand(scanner));
        commands.put("history", new HistoryCommand(history));
        commands.put("remove_all_by_difficulty", new RemoveAllByDifficultyCommand(scanner));
        commands.put("print_descending", new PrintDescendingCommand());
        commands.put("print_field_ascending_author", new PrintFieldAscendingAuthorCommand());

        return commands;
    }
}
