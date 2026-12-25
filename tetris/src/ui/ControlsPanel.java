package ui;

import javax.swing.JPanel;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class ControlsPanel extends JPanel {
    private static final int COLUMN_GAP = 24;
    private static final int ROW_HEIGHT = 25;

    private static final String[][] CONTROLS = {
            {"← / A", "Влево"},
            {"→ / D", "Вправо"},
            {"↓ / S", "Вниз"},
            {"↑ / E", "Поворот"},
            {"Пробел", "Рывок"}
    };

    public ControlsPanel() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();

        try {
            Theme.smoothText(g2d);
            int titleY = getHeight() - 232;

            g2d.setFont(Theme.TITLE_FONT);
            g2d.setColor(Theme.SECONDARY_TEXT);
            Theme.drawCentered(g2d, "УПРАВЛЕНИЕ", getWidth(), titleY);

            g2d.setFont(Theme.TEXT_FONT);
            FontMetrics metrics = g2d.getFontMetrics();
            int keyWidth = 0;
            int actionWidth = 0;

            for (String[] row : CONTROLS) {
                keyWidth = Math.max(keyWidth, metrics.stringWidth(row[0]));
                actionWidth = Math.max(actionWidth, metrics.stringWidth(row[1]));
            }

            // центрируем обе колонки вместе
            int width = keyWidth + COLUMN_GAP + actionWidth;
            int x = (getWidth() - width) / 2;
            int y = titleY + 32;

            for (String[] row : CONTROLS) {
                g2d.setColor(Theme.TEXT);
                g2d.drawString(row[0], x, y);
                g2d.setColor(Theme.SECONDARY_TEXT);
                g2d.drawString(row[1], x + keyWidth + COLUMN_GAP, y);
                y += ROW_HEIGHT;
            }
        } finally {
            g2d.dispose();
        }
    }
}
