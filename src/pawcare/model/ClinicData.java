package pawcare.model;

import java.util.ArrayList;
import java.util.List;

/** The Model: the clinic's data, held in ArrayLists. */
public class ClinicData {

    private final List<Visit> visits = new ArrayList<>();
    private final List<Category> categories = new ArrayList<>();

    public List<Visit> getVisits() { return visits; }
    public List<Category> getCategories() { return categories; }
}
