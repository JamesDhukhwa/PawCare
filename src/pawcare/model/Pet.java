package pawcare.model;

/** A pet together with the person who owns it. */
public class Pet {

    private final String name;
    private final String species;
    private final int age;
    private final String ownerName;
    private final String ownerPhone;

    public Pet(String name, String species, int age, String ownerName, String ownerPhone) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
    }

    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }
    public String getOwnerName() { return ownerName; }
    public String getOwnerPhone() { return ownerPhone; }
}
