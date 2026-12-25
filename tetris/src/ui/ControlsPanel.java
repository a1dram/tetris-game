package ui;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class ControlsPanel extends JPanel {
    private static final Color KEY_COLOR = new Color(0x2A3038);
    private static final int KEY_WIDTH = 34;
    private static final int KEY_HEIGHT = 25;
    private static final int KEY_GAP = 7;
    private static final int GROUP_WIDTH = 2 * KEY_WIDTH + KEY_GAP;
    private static final int ROW_HEIGHT = 33;
    private static final String[][] CONTROLS = {
            {"←", "A", "Влево"},
            {"→", "D", "Вправо"},
            {"↓", "S", "Вниз"},
            {"↑", "E", "Поворот"},
            {"Пробел", "", "Рывок"},
            {"Esc", "", "Пауза"}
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
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int x = Theme.PADDING;
            int dividerY = getHeight() - BoardPanel.BOARD_HEIGHT / 2;
            g2d.setColor(Theme.DIVIDER);
            g2d.drawLine(x, dividerY, getWidth() - x, dividerY);
            g2d.setFont(Theme.TITLE_FONT);
            g2d.setColor(Theme.TEXT);
            g2d.drawString("УПРАВЛЕНИЕ", x, dividerY + 44);

            int y = dividerY + 61;
            for (String[] row : CONTROLS) {
                if (row[1].isEmpty()) {
                    drawKey(g2d, row[0], x, y, GROUP_WIDTH);
                } else {
                    drawKey(g2d, row[0], x, y, KEY_WIDTH);
                    drawKey(g2d, row[1], x + KEY_WIDTH + KEY_GAP, y, KEY_WIDTH);
                }
                g2d.setFont(Theme.TEXT_FONT);
                g2d.setColor(Theme.SECONDARY_TEXT);
                g2d.drawString(row[2], x + GROUP_WIDTH + 16, baseline(g2d, y));
                y += ROW_HEIGHT;
            }
        } finally {
            g2d.dispose();
        }
    }

    private int baseline(Graphics2D g, int y) {
        FontMetrics metrics = g.getFontMetrics();
        return y + (KEY_HEIGHT - metrics.getHeight()) / 2 + metrics.getAscent();
    }

    private void drawKey(Graphics2D g, String key, int x, int y, int width) {
        g.setColor(KEY_COLOR);
        g.fillRoundRect(x, y, width, KEY_HEIGHT, 7, 7);
        g.setColor(Theme.TEXT);
        g.setFont(Theme.TITLE_FONT.deriveFont(15f));
        int offset = (width - g.getFontMetrics().stringWidth(key)) / 2;
        g.drawString(key, x + offset, baseline(g, y));
    }
}
