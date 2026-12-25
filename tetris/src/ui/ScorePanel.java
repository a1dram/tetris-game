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
            drawValue(g2d, "СЧЁТ", score, Theme.TITLE_Y, Theme.SCORE_FONT);
            drawValue(g2d, "РЕКОРД", Math.max(highScore, score), 128, Theme.RECORD_FONT);

            // нижние показатели привязаны к высоте поля
            int levelY = getHeight() - 263;
            drawValue(g2d, "УРОВЕНЬ", gameScore.getLevel(), levelY, Theme.VALUE_FONT);
            drawProgressBar(g2d, levelY + 51);
            drawValue(g2d, "ЛИНИИ", gameScore.getLines(), getHeight() - 136, Theme.VALUE_FONT);
        } finally {
            g2d.dispose();
        }
    }

    private void drawValue(Graphics2D g, String title, int value, int y, Font font) {
        g.setColor(Theme.SECONDARY_TEXT);
        g.setFont(Theme.TITLE_FONT);
        g.drawString(title, Theme.PADDING, y);

        String text = format.format(value);
        int width = getWidth() - 2 * Theme.PADDING;

        g.setFont(font);
        int textWidth = g.getFontMetrics().stringWidth(text);
        if (textWidth > width) {
            g.setFont(font.deriveFont(font.getSize2D() * width / textWidth));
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
