package pawcare.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JComponent;

/** A paw print drawn with code, so the project needs no image files. */
public class PawLogo extends JComponent {

    private final Color color;

    public PawLogo(int size, Color color) {
        this.color = color;
        setPreferredSize(new Dimension(size, size));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(color);
        int s = Math.min(getWidth(), getHeight());
        g.fillOval(s * 27 / 100, s * 48 / 100, s * 46 / 100, s * 40 / 100);   // main pad
        g.fillOval(s * 6 / 100, s * 34 / 100, s * 19 / 100, s * 24 / 100);    // four toes
        g.fillOval(s * 26 / 100, s * 12 / 100, s * 20 / 100, s * 27 / 100);
        g.fillOval(s * 54 / 100, s * 12 / 100, s * 20 / 100, s * 27 / 100);
        g.fillOval(s * 75 / 100, s * 34 / 100, s * 19 / 100, s * 24 / 100);
        g.dispose();
    }
}
