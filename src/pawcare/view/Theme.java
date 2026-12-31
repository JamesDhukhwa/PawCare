package pawcare.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.basic.BasicButtonUI;

/** Colours, fonts and helpers shared by the screens, so code is not repeated. */
public final class Theme {

    public static final Color PRIMARY = new Color(0x0F766E);
    public static final Color GREY = new Color(0x4B5563);
    public static final Color BACKGROUND = new Color(0xF3F6F5);
    public static final Color TEXT = new Color(0x1F2937);

    public static final Font TITLE = new Font(Font.SANS_SERIF, Font.BOLD, 22);
    public static final Font HEADING = new Font(Font.SANS_SERIF, Font.BOLD, 15);
    public static final Font BODY = new Font(Font.SANS_SERIF, Font.PLAIN, 13);
    public static final Font BOLD = new Font(Font.SANS_SERIF, Font.BOLD, 13);

    private Theme() {
    }

    /** Uses the same Java look on every computer. */
    public static void apply() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException e) {
            System.err.println("Using the default look: " + e.getMessage());
        }
        for (String key : new String[]{"Label.font", "TextField.font", "ComboBox.font",
            "Table.font", "OptionPane.messageFont"}) {
            UIManager.put(key, BODY);
        }
    }

    public static JButton button(String text, Color color) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setFont(BOLD);
        button.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static JLabel label(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Please check", JOptionPane.ERROR_MESSAGE);
    }
}
