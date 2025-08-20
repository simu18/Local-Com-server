//package manager;
//
//import command.*;
//
//import java.util.HashMap;
//import java.util.LinkedList;
//import java.util.Map;
//import java.util.Scanner;
//
///**
// * Handles user input in interactive mode using command system.
// */
//public class InputManager {
//    private final Scanner scanner;
//    private final CollectionManager collectionManager;
//    private final Map<String, Command> commandMap;
//    private final LinkedList<String> history;  //= new LinkedList<>();
//
//
//
//    public InputManager(CollectionManager collectionManager, String fileName) {
//        this.scanner = new Scanner(System.in);
//        this.collectionManager = collectionManager;
//        this.commandMap = new HashMap<>();
//        this.history = new LinkedList<>();
//
//        // Register commands
//        commandMap.put("help", new HelpCommand(commandMap));
//        commandMap.put("show", new ShowCommand());
//        commandMap.put("exit", new ExitCommand());
//        commandMap.put("add", new AddCommand(scanner));
//        commandMap.put("save", new SaveCommand(fileName));
//        commandMap.put("update", new UpdateCommand(scanner));
//        commandMap.put("remove_by_id", new RemoveByIdCommand(scanner));
//        commandMap.put("add_if_min", new AddIfMinCommand(scanner));
//        commandMap.put("remove_lower", new RemoveLowerCommand(scanner));
//        commandMap.put("clear", new ClearCommand());
//        commandMap.put("history", new HistoryCommand(history));
//        commandMap.put("print_descending", new PrintDescendingCommand());
//        commandMap.put("print_field_ascending_author", new PrintFieldAscendingAuthorCommand());
//        commandMap.put("remove_all_by_difficulty", new RemoveAllByDifficultyCommand(scanner));
//        commandMap.put("info", new InfoCommand());
//        commandMap.put("execute_script", new ExecuteScriptCommand(scanner));
//
//
//    }
//    public void executeLine(String input, CollectionManager manager, Scanner scanner) {
//        String[] split = input.trim().split(" ", 2);
//        String commandName = split[0];
//
//        Command command = commandMap.get(commandName);
//        if (command != null) {
//            command.execute(manager);
//        } else {
//            System.out.println("❌ Unknown command in script: " + commandName);
//        }
//    }
//
//
//
//
//
//    public void runInteractiveMode() {
//        System.out.println("Enter a command (type 'help' for options):");
//
//        while (true) {
//            System.out.print("> ");
//            String input = scanner.nextLine().trim();
//
//            Command command = commandMap.get(input);
//
//            if (command != null) {
//                if (!input.isEmpty()) {
//                    history.add(input.split(" ")[0]);
//                    if (history.size() > 8) history.removeFirst();
//                }
//                command.execute(collectionManager);
//            } else {
//                System.out.println("Unknown command. Type 'help' for a list of available commands.");
//            }
//        }
//    }
//
//
//}

package manager;

import command.*;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;

/**
 * Handles user input in interactive mode using command system.
 */
public class InputManager {
    private final Scanner scanner;
    private final CollectionManager collectionManager;
    private final Map<String, Command> commandMap;
    private final LinkedList<String> history;


    public InputManager(CollectionManager collectionManager, String fileName, LinkedList<String> history) {
        this.scanner = new Scanner(System.in);
        this.collectionManager = collectionManager;
        this.history = history;
        this.commandMap = CommandRegistry.getCommands(scanner, fileName, history);

       // this.commandMap = CommandRegistry.getCommands(scanner, fileName, history);
        // Inject dynamic values like history or filename where needed
        commandMap.put("save", new SaveCommand(fileName));
        commandMap.put("history", new HistoryCommand(history));
    }

    /**
     * Executes a single command line (used for script execution).
     */
    public void executeLine(String input, CollectionManager manager, Scanner scanner) {
        String[] split = input.trim().split(" ", 2);
        String commandName = split[0];
        String argument = split.length > 1 ? split[1] : null;

        Command command = commandMap.get(commandName);

        if (command != null) {
            if (argument != null) {
                command.execute(manager, argument);
            } else {
                command.execute(manager);
            }
        } else {
            System.out.println("❌ Unknown command in script: " + commandName);
        }
    }


    /**
     * Starts the interactive input loop.
     */
    public void runInteractiveMode() {
        System.out.println("Enter a command (type 'help' for options):");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            Command command = commandMap.get(input);

            if (command != null) {
                if (!input.isEmpty()) {
                    history.add(input.split(" ")[0]);
                    if (history.size() > 8) history.removeFirst();
                }
                command.execute(collectionManager);
            } else {
                System.out.println("Unknown command. Type 'help' for a list of available commands.");
            }
        }
    }
}
