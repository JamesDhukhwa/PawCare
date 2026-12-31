package pawcare.model;

/** A type of clinic service, such as Vaccination or Surgery. */
public class Category {

    private final String name;

    public Category(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    /** Two categories are the same if their names match, ignoring capital letters. */
    @Override
    public boolean equals(Object other) {
        return other instanceof Category category && name.equalsIgnoreCase(category.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return name;
    }
}
