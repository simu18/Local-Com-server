package manager;

import java.util.Scanner;
import java.util.function.Predicate;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String promptString(String message, boolean allowEmpty) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (allowEmpty || !input.isEmpty()) return input;
            System.out.println("❌ Input cannot be empty.");
        }
    }

    public <T> T promptParsed(String message, Parser<T> parser, Predicate<T> validator, String errorMsg) {
        while (true) {
            System.out.print(message);
            try {
                T value = parser.parse(scanner.nextLine().trim());
                if (validator == null || validator.test(value)) return value;
                System.out.println("❌ " + errorMsg);
            } catch (Exception e) {
                System.out.println("❌ Invalid input. Try again.");
            }
        }
    }
    public <E extends Enum<E>> E promptEnum(String message, Class<E> enumClass) {
        while (true) {
            System.out.println(message + java.util.Arrays.toString(enumClass.getEnumConstants()));
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return Enum.valueOf(enumClass, input);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid input. Please enter one of the listed options.");
            }
        }
    }

    public <E extends Enum<E>> E promptEnumOptional(String message, Class<E> enumClass) {
        while (true) {
            System.out.println(message + java.util.Arrays.toString(enumClass.getEnumConstants()));
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.isEmpty()) return null;

            try {
                return Enum.valueOf(enumClass, input);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid input. Please try again or press Enter to skip.");
            }
        }
    }


    public <T> T promptOptionalParsed(String message, Parser<T> parser, Predicate<T> validator, String errorMsg) {
        while (true) {
            System.out.print(message);
            String inputStr = scanner.nextLine().trim();

            if (inputStr.isEmpty()) return null; // Accept as null (skipped)

            try {
                T value = parser.parse(inputStr);
                if (validator == null || validator.test(value)) return value;
                System.out.println("❌ " + errorMsg);
            } catch (Exception e) {
                System.out.println("❌ Invalid input. Please try again or press Enter to skip.");
            }
        }
    }



    public interface Parser<T> {
        T parse(String input) throws Exception;
    }
}
