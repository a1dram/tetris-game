package ui;

import game.Board;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class BoardPanel extends JPanel {
    private static final int CELL_SIZE = 30;
    private static final int GRID_SIZE = 1;

    private static final int BOARD_WIDTH =
            Board.COLS * CELL_SIZE + GRID_SIZE;
    private static final int BOARD_HEIGHT =
            Board.ROWS * CELL_SIZE + GRID_SIZE;

    private static final Color BACKGROUND_COLOR =
            new Color(6, 12, 27);
    private static final Color GRID_COLOR =
            new Color(35, 45, 65);
    private static final Color BLOCK_COLOR = new Color(120, 240, 190);

    private final Board board;

    public BoardPanel(Board board) {
        this.board = board;

        setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        setBackground(BACKGROUND_COLOR);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawCells(g);
        drawGrid(g);
    }

    // заполненные клетки
    private void drawCells(Graphics g) {
        g.setColor(BLOCK_COLOR);

        for (int row = 0; row < Board.ROWS; ++row) {
            for (int col = 0; col < Board.COLS; ++col) {
                if (board.getCell(row, col) != 0) {
                    int x = col * CELL_SIZE;
                    int y = row * CELL_SIZE;

                    g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                }
            }
        }
    }

    // сетка
    private void drawGrid(Graphics g) {
        g.setColor(GRID_COLOR);

        for (int col = 0; col <= Board.COLS; ++col) {
            int x = col * CELL_SIZE;
            g.fillRect(x, 0, GRID_SIZE, BOARD_HEIGHT);
        }

        for (int row = 0; row <= Board.ROWS; ++row) {
            int y = row * CELL_SIZE;
            g.fillRect(0, y, BOARD_WIDTH, GRID_SIZE);
        }


    }

}
