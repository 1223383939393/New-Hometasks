import javax.swing.*;
import java.awt.*;

public class GallowsPane extends JPanel {
    private int errors = 0;

    public GallowsPane() {
        setPreferredSize(new Dimension(240, 300));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
    }

    public void setErrors(int errors) {
        this.errors = errors;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(3f));
        g2.setColor(Color.DARK_GRAY);

        // Основание и стойка виселицы
        g2.drawLine(30, 270, 150, 270);
        g2.drawLine(60, 270, 60, 30);
        g2.drawLine(60, 30, 160, 30);
        g2.drawLine(160, 30, 160, 60);

        g2.setColor(Color.BLACK);
        // 1. Голова
        if (errors >= 1) {
            g2.drawOval(140, 60, 40, 40);
        }
        // 2. Туловище
        if (errors >= 2) {
            g2.drawLine(160, 100, 160, 175);
        }
        // 3. Левая рука
        if (errors >= 3) {
            g2.drawLine(160, 115, 130, 150);
        }
        // 4. Правая рука
        if (errors >= 4) {
            g2.drawLine(160, 115, 190, 150);
        }
        // 5. Левая нога
        if (errors >= 5) {
            g2.drawLine(160, 175, 135, 225);
        }
        // 6. Правая нога
        if (errors >= 6) {
            g2.drawLine(160, 175, 185, 225);
        }
        // 7. Поражение (> 6 ошибок) — грустные глаза
        if (errors > 6) {
            g2.setColor(Color.RED);
            g2.drawLine(150, 72, 156, 78);
            g2.drawLine(156, 72, 150, 78);
            g2.drawLine(164, 72, 170, 78);
            g2.drawLine(170, 72, 164, 78);
        }
    }
}
