package main;

import manager.InputManager;
import io.CSVHandler;
import manager.CollectionManager;

import java.util.LinkedList;

/**
 * Main entry point for the LabWork Manager program.
 */
public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Main <filename.csv>");
            return;
        }

        String fileName = args[0];
        CollectionManager manager = new CollectionManager();

        // CSV lod kora
        CSVHandler.loadFromCSV(fileName, manager);

        System.out.println("Collection initialized.");
        System.out.println("Initialization time: " + manager.getInitTime());
        System.out.println("Number of elements loaded: " + manager.size());

        LinkedList<String> history = new LinkedList<>();
        InputManager inputManager = new InputManager(manager, fileName, history);
        inputManager.runInteractiveMode();



    }
}
