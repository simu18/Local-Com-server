package model;

import java.time.LocalDate;

/**
 * Represents a lab work entry with all its related data.
 */
public class LabWork implements Comparable<LabWork> {
    private Long id; // Auto-generated, must be > 0, unique
    private String name; // Not null, not empty
    private Coordinates coordinates; // Not null
    private LocalDate creationDate; // Auto-generated
    private Long minimalPoint; // > 0, not null


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public Long getMinimalPoint() {
        return minimalPoint;
    }

    public Integer getAveragePoint() {
        return averagePoint;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public Person getAuthor() {
        return author;
    }


    private Integer averagePoint; // > 0, not null
    private Difficulty difficulty; // Not null
    private Person author; // Not null

    public LabWork(Long id, String name, Coordinates coordinates, LocalDate creationDate,
                   Long minimalPoint, Integer averagePoint, Difficulty difficulty, Person author) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.minimalPoint = minimalPoint;
        this.averagePoint = averagePoint;
        this.difficulty = difficulty;
        this.author = author;
    }

    @Override
    public int compareTo(LabWork other) {
        return this.minimalPoint.compareTo(other.minimalPoint);
    }

    // Getters and setters will be added later when needed

    @Override
    public String toString() {
        return "LabWork{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", minimalPoint=" + minimalPoint +
                ", averagePoint=" + averagePoint +
                ", difficulty=" + difficulty +
                ", author=" + author +
                '}';
    }
}
