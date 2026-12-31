package pawcare.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import pawcare.controller.ClinicController;

/** The first screen: only the clinic administrator can continue. */
public class LoginFrame extends JFrame {

    private final ClinicController controller;
    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);

    public LoginFrame(ClinicController controller) {
        super("PawCare - Login");
        this.controller = controller;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2));
        add(brandPanel());
        add(formPanel());
        setSize(760, 440);
        setLocationRelativeTo(null);
    }

    private JPanel brandPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Theme.PRIMARY);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.insets = new Insets(4, 4, 4, 4);
        panel.add(new PawLogo(120, Color.WHITE), c);
        panel.add(Theme.label("PawCare", new Font(Font.SANS_SERIF, Font.BOLD, 34), Color.WHITE), c);
        panel.add(Theme.label("Pet Clinic Manager", Theme.HEADING, Color.WHITE), c);
        return panel;
    }

    private JPanel formPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 8, 4, 8);
        panel.add(Theme.label("Admin Login", Theme.TITLE, Theme.TEXT), c);
        panel.add(Theme.label("Username", Theme.BOLD, Theme.TEXT), c);
        panel.add(usernameField, c);
        panel.add(Theme.label("Password", Theme.BOLD, Theme.TEXT), c);
        panel.add(passwordField, c);
        JButton loginButton = Theme.button("Log in", Theme.PRIMARY);
        loginButton.addActionListener(e -> login());
        c.insets = new Insets(14, 8, 4, 8);
        panel.add(loginButton, c);
        getRootPane().setDefaultButton(loginButton);   // Enter key logs in
        return panel;
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            Theme.error(this, "Enter both your username and password.");
        } else if (!controller.login(username, password)) {
            passwordField.setText("");
            Theme.error(this, "Incorrect username or password.");
        } else {
            new MainFrame(controller).setVisible(true);
            dispose();
        }
    }
}
