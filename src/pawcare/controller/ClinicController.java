package pawcare.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import pawcare.model.Category;
import pawcare.model.ClinicData;
import pawcare.model.Pet;
import pawcare.model.Visit;

/** The Controller: screens call this class, and it reads or changes the Model. */
public class ClinicController {

    private final ClinicData data = new ClinicData();

    public ClinicController() {
        addSampleData();
    }

    public boolean login(String username, String password) {
        return "admin".equals(username) && "admin123".equals(password);
    }

    /** Returns a copy, so a screen cannot change the real list by mistake. */
    public List<Visit> getVisits() {
        return new ArrayList<>(data.getVisits());
    }

    public List<Category> getCategories() {
        return new ArrayList<>(data.getCategories());
    }

    /**
     * Checks the input and adds a visit dated today.
     * An IllegalArgumentException carries the message shown to the user.
     */
    public void addVisit(String title, String petName, String species, String ageText,
            String ownerName, String phone, Category category, String feeText) {
        if (title.isBlank() || petName.isBlank() || ownerName.isBlank()) {
            throw new IllegalArgumentException("Title, pet name and owner cannot be empty.");
        }
        if (!phone.trim().matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
        }
        int age;
        double fee;
        try {
            age = Integer.parseInt(ageText.trim());
            fee = Double.parseDouble(feeText.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Age and fee must be numbers.");
        }
        if (age < 0 || fee < 0 || !Double.isFinite(fee)) {
            throw new IllegalArgumentException("Age and fee cannot be negative.");
        }
        Pet pet = new Pet(petName.trim(), species, age, ownerName.trim(), phone.trim());
        int id = data.getVisits().size() + 1;
        data.getVisits().add(
                new Visit(id, title.trim(), pet, category, LocalDate.now(), fee, ""));
    }

    /** Six records so the screen is not empty when the program starts. */
    private void addSampleData() {
        for (String name : new String[]{"Check-up", "Vaccination", "Surgery",
            "Dental", "Grooming", "Emergency"}) {
            data.getCategories().add(new Category(name));
        }
        sample("Annual health check", "Bruno", "Dog", 4, "Sita Shrestha", "9800000001", 0, 38, 1200);
        sample("Rabies booster", "Mimi", "Cat", 2, "Ram Maharjan", "9800000002", 1, 26, 900);
        sample("Tooth cleaning", "Rocky", "Dog", 7, "Anita Tamang", "9800000003", 3, 19, 2500);
        sample("Fur trim and bath", "Coco", "Rabbit", 1, "Bikash Thapa", "9800000004", 4, 12, 800);
        sample("Leg wound stitches", "Kali", "Dog", 3, "Puja Shakya", "9800000005", 5, 6, 4500);
        sample("Beak and wing check", "Mitthu", "Bird", 5, "Suman Gurung", "9800000006", 0, 2, 700);
    }

    private void sample(String title, String petName, String species, int age,
            String owner, String phone, int category, int daysAgo, double fee) {
        data.getVisits().add(new Visit(data.getVisits().size() + 1, title,
                new Pet(petName, species, age, owner, phone),
                data.getCategories().get(category),
                LocalDate.now().minusDays(daysAgo), fee, ""));
    }
}
