package ui;

import game.GameScore;

import javax.swing.JPanel;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.text.NumberFormat;
import java.util.Locale;

public class ScorePanel extends JPanel {
    private static final int PROGRESS_HEIGHT = 6;
    private static final int SEGMENT_GAP = 4;

    private final GameScore gameScore;
    private final int highScore;
    private final NumberFormat format = NumberFormat.getIntegerInstance(
            Locale.forLanguageTag("ru-RU")
    );

    public ScorePanel(GameScore gameScore, int highScore) {
        this.gameScore = gameScore;
        this.highScore = highScore;

        setOpaque(false);

        setPreferredSize(new Dimension(
                Theme.PANEL_WIDTH,
                BoardPanel.BOARD_HEIGHT
        ));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();

        try {
            Theme.smoothText(g2d);

            int score = gameScore.getScore();
            drawValue(g2d, "СЧЁТ", score, Theme.TITLE_Y, Theme.SCORE_FONT.deriveFont(46f));
            drawRecord(g2d, Math.max(highScore, score));

            // нижние показатели привязаны к высоте поля
            int dividerY = getHeight() - BoardPanel.BOARD_HEIGHT / 2;
            g2d.setColor(Theme.DIVIDER);
            g2d.drawLine(Theme.PADDING, dividerY, getWidth() - Theme.PADDING, dividerY);
            int levelY = dividerY + 44;
            drawValue(g2d, "УРОВЕНЬ", gameScore.getLevel(), levelY, Theme.VALUE_FONT);
            drawProgressBar(g2d, levelY + 51);
            drawValue(g2d, "ЛИНИИ", gameScore.getLines(), getHeight() - 136, Theme.VALUE_FONT);
        } finally {
            g2d.dispose();
        }
    }

    private void drawRecord(Graphics2D g, int record) {
        g.setFont(Theme.TITLE_FONT);
        int x = Theme.PADDING + g.getFontMetrics().stringWidth("РЕКОРД") + 14;
        String text = format.format(record);
        g.setFont(Theme.RECORD_FONT);
        if (x + g.getFontMetrics().stringWidth(text) > getWidth() - Theme.PADDING) {
            drawValue(g, "РЕКОРД", record, 130, Theme.RECORD_FONT);
            return;
        }

        g.setFont(Theme.TITLE_FONT);
        g.setColor(Theme.SECONDARY_TEXT);
        g.drawString("РЕКОРД", Theme.PADDING, 130);
        g.setFont(Theme.RECORD_FONT);
        g.setColor(Theme.TEXT);
        g.drawString(text, x, 130);
    }

    private void drawValue(Graphics2D g, String title, int value, int y, Font font) {
        g.setColor(Theme.SECONDARY_TEXT);
        g.setFont(Theme.TITLE_FONT);
        g.drawString(title, Theme.PADDING, y);

        String text = format.format(value);
        int width = getWidth() - 2 * Theme.PADDING;

        g.setFont(font);
        // Метрики округляются до пикселей, поэтому проверяем итоговую ширину.
        while (g.getFontMetrics().stringWidth(text) > width && g.getFont().getSize() > 1) {
            g.setFont(font.deriveFont(g.getFont().getSize2D() - 1f));
        }

        g.setColor(Theme.TEXT);
        g.drawString(text, Theme.PADDING, y + font.getSize() + 6);
    }

    // один сегмент на каждую линию текущего уровня
    private void drawProgressBar(Graphics2D g, int y) {
        int required = gameScore.getRequiredLines();
        int current = gameScore.getLevelLines();
        int width = getWidth() - 2 * Theme.PADDING;
        int available = width - (required - 1) * SEGMENT_GAP;

        for (int i = 0; i < required; ++i) {
            int start = i * available / required;
            int end = (i + 1) * available / required;
            int x = Theme.PADDING + start + i * SEGMENT_GAP;

            g.setColor(i < current ? Theme.ACCENT : Theme.PROGRESS_BACKGROUND);
            g.fillRect(x, y, end - start, PROGRESS_HEIGHT);
        }
    }
}
