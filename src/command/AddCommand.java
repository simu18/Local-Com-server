package command;

import manager.CollectionManager;
import manager.InputHelper;
import model.*;

import java.time.LocalDate;
import java.util.Scanner;


public class AddCommand implements Command {
    private final Scanner scanner;

    public AddCommand(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "add";
    }

    @Override
    public String getDescription() {
        return "Adds a new LabWork to the collection.";
    }

    @Override
    public void execute(CollectionManager manager) {
        try {
            InputHelper input = new InputHelper(scanner);
            LabWork labWork = promptLabWork(input);
            if (labWork != null) {
                manager.addLabWork(labWork);
                System.out.println("LabWork successfully added ✅");
            }
        } catch (Exception e) {
            System.out.println("❌ Error: Invalid input. Please try again.");
        }
    }

    private long generateId() {
        return System.currentTimeMillis() % 100000; // Simple unique id
    }

    public LabWork promptLabWorkWithoutID() {
        return promptLabWork(new InputHelper(scanner));
    }

    private LabWork promptLabWork(InputHelper input) {
        String name = input.promptString("Enter name: ", false);
        double x = input.promptParsed("Enter coordinates.x (double > -928): ", Double::parseDouble, val -> val > -928, "Must be > -928");
        long y = input.promptParsed("Enter coordinates.y (long): ", Long::parseLong, null, "");
        Coordinates coordinates = new Coordinates(x, y);

        Long minPoint = input.promptParsed("Enter minimalPoint (Long > 0): ", Long::parseLong, val -> val > 0, "Must be > 0");
        Integer avgPoint = input.promptParsed("Enter averagePoint (Integer > 0): ", Integer::parseInt, val -> val > 0, "Must be > 0");

        Difficulty difficulty = input.promptEnum("Choose difficulty: ", Difficulty.class);

        String authorName = input.promptString("Enter author's name: ", false);

        String passportID = input.promptString("Enter passportID (or press Enter to leave null): ", true);
        passportID = passportID.isEmpty() ? null : passportID;



        //System.out.println("Choose eye color: " + java.util.Arrays.toString(Color.values()));
        // Color eyeColor = Color.valueOf(input.promptString("", false));
        Color eyeColor = input.promptEnum("Choose Eye Color: ", Color.class);

        //System.out.println("Choose hair color (or press Enter to leave null): " + java.util.Arrays.toString(Color.values()));
        //String hairColorStr = input.promptString("", true);
        //Color hairColor = hairColorStr.isEmpty() ? null : Color.valueOf(hairColorStr);

        Color hairColor = input.promptEnumOptional("Choose hair color (or press Enter to skip): ", Color.class);



        //System.out.println("Choose nationality: " + java.util.Arrays.toString(Country.values()));
        //Country nationality = Country.valueOf(input.promptString("", false));

        Country nationality = input.promptEnum("Choose nationality: ", Country.class);

        long locX = input.promptParsed("Enter location.x (long): ", Long::parseLong, null, "");
        float locY = input.promptParsed("Enter location.y (float): ", Float::parseFloat, null, "");
        Float locZ = input.promptParsed("Enter location.z (Float): ", Float::parseFloat, null, "");

        Location location = new Location(locX, locY, locZ);
        Person author = new Person(authorName, passportID, eyeColor, hairColor, nationality, location);

        return new LabWork(generateId(), name, coordinates, LocalDate.now(), minPoint, avgPoint, difficulty, author);
    }
}
