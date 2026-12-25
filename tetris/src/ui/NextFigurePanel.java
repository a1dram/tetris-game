package ui;

import figures.Figure;
import game.GameState;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class NextFigurePanel extends JPanel {
    private static final int CELL_SIZE = 30;
    private static final int HEADER_HEIGHT = 64;
    private static final int PREVIEW_HEIGHT = 200;
    private static final Color PREVIEW_BACKGROUND = new Color(0x0E1115);

    private final GameState gameState;

    public NextFigurePanel(GameState gameState) {
        this.gameState = gameState;

        setOpaque(false);
        setPreferredSize(new Dimension(Theme.PANEL_WIDTH, PREVIEW_HEIGHT));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();

        try {
            Theme.smoothText(g2d);
            g2d.setFont(Theme.TITLE_FONT);
            g2d.setColor(Theme.TEXT);
            g2d.drawString("ДАЛЬШЕ", Theme.PADDING, Theme.TITLE_Y);

            g2d.setColor(PREVIEW_BACKGROUND);
            g2d.fillRect(Theme.PADDING, HEADER_HEIGHT,
                    getWidth() - 2 * Theme.PADDING, getHeight() - HEADER_HEIGHT);

            drawFigure(g2d, gameState.getNextFigure());
        } finally {
            g2d.dispose();
        }
    }

    private void drawFigure(Graphics2D g, Figure figure) {
        int width = figure.getWidth() * CELL_SIZE;
        int height = figure.getHeight() * CELL_SIZE;

        int x = (getWidth() - width) / 2;
        int y = HEADER_HEIGHT + (getHeight() - HEADER_HEIGHT - height) / 2;

        g.setColor(FigureColors.getColor(figure.getId()));

        for (int row = 0; row < figure.getHeight(); ++row) {
            for (int col = 0; col < figure.getWidth(); ++col) {
                if (figure.isOccupied(row, col)) {
                    g.fillRect(x + col * CELL_SIZE, y + row * CELL_SIZE,
                            CELL_SIZE - 1, CELL_SIZE - 1);
                }
            }
        }
    }
}
