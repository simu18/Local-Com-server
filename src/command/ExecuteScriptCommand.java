package command;

import manager.CollectionManager;
import manager.InputManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.Set;

/**
 * Executes commands from a script file, with recursion protection and shared history.
 */
public class ExecuteScriptCommand implements Command {
    private final Scanner scanner;
    private final LinkedList<String> history;
    private static final Set<String> executingScripts = new HashSet<>();
    private String lastArgument;

    public ExecuteScriptCommand(Scanner scanner, LinkedList<String> history) {
        this.scanner = scanner;
        this.history = history;
    }

    @Override
    public String getName() {
        return "execute_script";
    }

    @Override
    public String getDescription() {
        return "Executes commands from the specified file (no recursion allowed).";
    }
    @Override
    public void execute(CollectionManager manager, String argument) {
        this.lastArgument = argument;
        execute(manager);
    }


    @Override
    public void execute(CollectionManager manager) {
       //System.out.print("Enter script file name: ");
       //String fileName = scanner.nextLine().trim();
        String fileName = this.lastArgument; // set from argument
        if (fileName == null || fileName.isEmpty()) {
            System.out.print("Enter script file name: ");
            fileName = scanner.nextLine().trim();
        }




        if (executingScripts.contains(fileName)) {
            System.out.println(" Recursion detected! Script '" + fileName + "' is already being executed.");
            return;
        }

        File file = new File(fileName);
        if (!file.exists() || !file.isFile()) {
            System.out.println(" File not found or invalid.");
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            executingScripts.add(fileName);

            InputManager scriptInputManager = new InputManager(manager, fileName, history);

            while (fileScanner.hasNextLine()) {
                String commandLine = fileScanner.nextLine().trim();
                if (!commandLine.isEmpty()) {
                    System.out.println("> " + commandLine);
                    scriptInputManager.executeLine(commandLine, manager, scanner);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println(" Could not open script file.");
        } finally {
            executingScripts.remove(fileName);
        }
    }
}
