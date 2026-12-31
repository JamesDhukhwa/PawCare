package pawcare.model;

import java.time.LocalDate;

/**
 * One clinic visit (the main record of the system).
 * A Visit "has a" Pet and "has a" Category. This is composition.
 * The fields are private and have only getters (encapsulation).
 */
public class Visit {

    private final int id;
    private final String title;
    private final Pet pet;
    private final Category category;
    private final LocalDate date;
    private final double fee;
    private final String notes;

    public Visit(int id, String title, Pet pet, Category category,
            LocalDate date, double fee, String notes) {
        this.id = id;
        this.title = title;
        this.pet = pet;
        this.category = category;
        this.date = date;
        this.fee = fee;
        this.notes = notes;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public Pet getPet() { return pet; }
    public Category getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public double getFee() { return fee; }
    public String getNotes() { return notes; }
}
