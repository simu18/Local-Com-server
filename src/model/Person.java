package model;

/**
 * Represents the author of a LabWork.
 */
public class Person {
    private String name; // Not null, not empty
    private String passportID; // Can be null
    private Color eyeColor; // Not null
    private Color hairColor; // Can be null
    private Country nationality; // Not null
    private Location location; // Not null

    public Person(String name, String passportID, Color eyeColor,
                  Color hairColor, Country nationality, Location location) {
        this.name = name;
        this.passportID = passportID;
        this.eyeColor = eyeColor;
        this.hairColor = hairColor;
        this.nationality = nationality;
        this.location = location;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', passportID='" + passportID +
                "', eyeColor=" + eyeColor + ", hairColor=" + hairColor +
                ", nationality=" + nationality + ", location=" + location + "}";
    }


    public String getName() {
        return name;
    }

    public String getPassportID() {
        return passportID;
    }

    public Color getEyeColor() {
        return eyeColor;
    }

    public Color getHairColor() {
        return hairColor;
    }

    public Country getNationality() {
        return nationality;
    }

    public Location getLocation() {
        return location;
    }

}
