package command;

import manager.CollectionManager;

/**
 * Interface for all commands.
 */
public interface Command {
    String getName();                 // Command name (like "help")
    String getDescription();
    void execute (CollectionManager manager);// Description to show in 'help'
   default void execute(CollectionManager manager, String argument){
       execute(manager);
   }; // Logic of the command
}
