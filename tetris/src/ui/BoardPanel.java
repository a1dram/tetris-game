package ui;

import game.Board;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class BoardPanel extends JPanel {
    private static final int CELL_SIZE = 30;

    private static final Color BACKGROUND_COLOR =
            new Color(6, 12, 27);
    private static final Color GRID_COLOR =
            new Color(35, 45, 65);

    private final Board board;

    public BoardPanel(Board board) {
        this.board = board;

        setPreferredSize(new Dimension(
                Board.COLS * CELL_SIZE,
                Board.ROWS * CELL_SIZE
        ));

        setBackground(BACKGROUND_COLOR);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int row = 0; row < Board.ROWS; ++row) {
            for (int col = 0; col < Board.COLS; ++col) {
                int x = col * CELL_SIZE;
                int y = row * CELL_SIZE;

                if (board.getCell(row, col) != 0) {
                    g.setColor(new Color(120, 240, 190));
                    g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                }
            }
        }

        g.setColor(GRID_COLOR);

        for (int col = 0; col < Board.COLS; ++col) {
            int x = col * CELL_SIZE;
            g.drawLine(x, 0, x, getHeight() - 1);
        }

        for (int row = 0; row < Board.ROWS; ++row) {
            int y = row * CELL_SIZE;
            g.drawLine(0, y, getHeight() - 1, y);
        }

        g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
    }

}
