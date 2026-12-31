package pawcare;

import javax.swing.SwingUtilities;
import pawcare.controller.ClinicController;
import pawcare.view.LoginFrame;
import pawcare.view.Theme;

/** Entry point of PawCare: Pet Clinic Manager. */
public class Main {

    public static void main(String[] args) {
        // Swing screens must be created on the Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            Theme.apply();
            ClinicController controller = new ClinicController();
            new LoginFrame(controller).setVisible(true);
        });
    }
}
