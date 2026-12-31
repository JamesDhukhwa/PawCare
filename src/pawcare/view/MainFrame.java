package pawcare.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import pawcare.controller.ClinicController;
import pawcare.model.Category;
import pawcare.model.Pet;
import pawcare.model.Visit;

/** The main screen: the list of visits and a small form to add one. */
public class MainFrame extends JFrame {

    private final ClinicController controller;
    private final DefaultTableModel model = new DefaultTableModel(new String[]{
        "ID", "Title", "Pet", "Species", "Owner", "Phone", "Category", "Date", "Fee (Rs.)"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTextField titleField = new JTextField();
    private final JTextField petField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JTextField ownerField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField feeField = new JTextField();
    private final JComboBox<String> speciesBox =
            new JComboBox<>(new String[]{"Dog", "Cat", "Rabbit", "Bird", "Other"});
    private final JComboBox<Category> categoryBox = new JComboBox<>();

    public MainFrame(ClinicController controller) {
        super("PawCare: Pet Clinic Manager");
        this.controller = controller;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(header(), BorderLayout.NORTH);
        add(visitTable(), BorderLayout.CENTER);
        add(addForm(), BorderLayout.SOUTH);
        setSize(1080, 640);
        setLocationRelativeTo(null);
        refreshTable();
    }

    private JPanel header() {
        JPanel title = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        title.setOpaque(false);
        title.add(new PawLogo(28, Color.WHITE));
        title.add(Theme.label("PawCare  |  Visit records", Theme.TITLE, Color.WHITE));

        JButton logout = Theme.button("Log out", Theme.GREY);
        logout.addActionListener(e -> {
            new LoginFrame(controller).setVisible(true);
            dispose();
        });

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        header.add(title, BorderLayout.WEST);
        header.add(logout, BorderLayout.EAST);
        return header;
    }

    private JScrollPane visitTable() {
        JTable table = new JTable(model);
        table.setRowHeight(26);
        table.getTableHeader().setFont(Theme.BOLD);
        table.getColumnModel().getColumn(0).setPreferredWidth(30);
        table.getColumnModel().getColumn(1).setPreferredWidth(170);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    private JPanel addForm() {
        JPanel fields = new JPanel(new GridLayout(0, 4, 10, 6));
        fields.setOpaque(false);
        for (String text : new String[]{"Visit title", "Category", "Pet name", "Species"}) {
            fields.add(Theme.label(text, Theme.BOLD, Theme.TEXT));
        }
        fields.add(titleField);
        fields.add(categoryBox);
        fields.add(petField);
        fields.add(speciesBox);
        for (String text : new String[]{"Pet age (years)", "Owner name",
            "Owner phone", "Fee (Rs.)"}) {
            fields.add(Theme.label(text, Theme.BOLD, Theme.TEXT));
        }
        fields.add(ageField);
        fields.add(ownerField);
        fields.add(phoneField);
        fields.add(feeField);
        controller.getCategories().forEach(categoryBox::addItem);

        JButton addButton = Theme.button("Add visit", Theme.PRIMARY);
        addButton.addActionListener(e -> addVisit());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttons.setOpaque(false);
        buttons.add(addButton);

        JPanel form = new JPanel(new BorderLayout(0, 10));
        form.setBackground(Theme.BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        form.add(Theme.label("Add a visit", Theme.HEADING, Theme.TEXT), BorderLayout.NORTH);
        form.add(fields, BorderLayout.CENTER);
        form.add(buttons, BorderLayout.SOUTH);
        return form;
    }

    /** View -> Controller -> Model, then the View reads the Model again. */
    private void addVisit() {
        try {
            controller.addVisit(titleField.getText(), petField.getText(),
                    (String) speciesBox.getSelectedItem(), ageField.getText(),
                    ownerField.getText(), phoneField.getText(),
                    (Category) categoryBox.getSelectedItem(), feeField.getText());
        } catch (IllegalArgumentException e) {
            Theme.error(this, e.getMessage());
            return;
        }
        refreshTable();
        for (JTextField field : new JTextField[]{titleField, petField, ageField,
            ownerField, phoneField, feeField}) {
            field.setText("");
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Visit v : controller.getVisits()) {
            Pet pet = v.getPet();
            model.addRow(new Object[]{v.getId(), v.getTitle(), pet.getName(), pet.getSpecies(),
                pet.getOwnerName(), pet.getOwnerPhone(), v.getCategory().getName(),
                v.getDate(), String.format(Locale.US, "%,.2f", v.getFee())});
        }
    }
}
