package io;

import model.*;
import manager.CollectionManager;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.StringTokenizer;


//ekhane reading and writing labwork data handel kora hoy

public class CSVHandler {
    public static void loadFromCSV(String fileName, CollectionManager manager) {
        try (InputStreamReader isr = new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8)) {
            BufferedReader reader = new BufferedReader(isr);
            String line;

            while ((line = reader.readLine()) != null) {
                LabWork labWork = parseLineToLabWork(line);
                if (labWork != null) {
                    manager.addLabWork(labWork);
                }
            }

            System.out.println("CSV loaded successfully.");

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + fileName);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void saveToCSV(String fileName, CollectionManager manager) {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            for (LabWork lw : manager.getAll()) {
                writer.write(convertLabWorkToCSV(lw));
                writer.newLine();
            }
            System.out.println("Collection saved to CSV.");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
    private static LabWork parseLineToLabWork(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length < 16) {
                System.err.println("Invalid CSV line (not 16 fields): " + line);
                return null;
            }

            Long id = Long.parseLong(parts[0]);
            String name = parts[1];
            double coordX = Double.parseDouble(parts[2]);
            long coordY = Long.parseLong(parts[3]);
            LocalDate creationDate = LocalDate.parse(parts[4]);
            Long minPoint = Long.parseLong(parts[5]);
            Integer avgPoint = Integer.parseInt(parts[6]);
            Difficulty difficulty = Difficulty.valueOf(parts[7]);

            // Person
            String personName = parts[8];
            String passportID = parts[9].isEmpty() ? null : parts[9];
            Color eyeColor = Color.valueOf(parts[10]);
            Color hairColor = parts[11].isEmpty() ? null : Color.valueOf(parts[11]);
            Country nationality = Country.valueOf(parts[12]);

            // Location
            long locX = Long.parseLong(parts[13]);
            float locY = Float.parseFloat(parts[14]);
            Float locZ = Float.parseFloat(parts[15]);

            Coordinates coordinates = new Coordinates(coordX, coordY);
            Location location = new Location(locX, locY, locZ);
            Person author = new Person(personName, passportID, eyeColor, hairColor, nationality, location);
            return new LabWork(id, name, coordinates, creationDate, minPoint, avgPoint, difficulty, author);

        } catch (Exception e) {
            System.err.println(" Failed to parse line: " + line);
            System.err.println("Reason: " + e.getMessage());
            return null;
        }
    }


    private static String convertLabWorkToCSV(LabWork lw) {
        return String.join(",",
                lw.getId().toString(),
                lw.getName(),
                String.valueOf(lw.getCoordinates().getX()),
                String.valueOf(lw.getCoordinates().getY()),
                lw.getCreationDate().toString(),
                lw.getMinimalPoint().toString(),
                lw.getAveragePoint().toString(),
                lw.getDifficulty().name(),
                lw.getAuthor().getName(),
                lw.getAuthor().getPassportID() != null ? lw.getAuthor().getPassportID() : "",
                lw.getAuthor().getEyeColor().name(),
                lw.getAuthor().getHairColor() != null ? lw.getAuthor().getHairColor().name() : "",
                lw.getAuthor().getNationality().name(),
                String.valueOf(lw.getAuthor().getLocation().getX()),
                String.valueOf(lw.getAuthor().getLocation().getY()),
                String.valueOf(lw.getAuthor().getLocation().getZ())
        );
    }
}
