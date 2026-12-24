package ui;

import game.Board;
import figures.Figure;
import game.GameState;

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

    private final GameState gameState;

    public BoardPanel(GameState gameState) {
        this.gameState = gameState;

        setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        setBackground(BACKGROUND_COLOR);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawCells(g);

        if (!gameState.isGameOver()) {
            drawFigure(g);
        }
        drawGrid(g);
    }

    private void drawBlock(Graphics g, int row, int col, int id) {
        int x = col * CELL_SIZE;
        int y = row * CELL_SIZE;

        g.setColor(FigureColors.getColor(id));
        g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
    }

    // заполненные клетки
    private void drawCells(Graphics g) {
        Board board = gameState.getBoard();

        for (int row = 0; row < Board.ROWS; ++row) {
            for (int col = 0; col < Board.COLS; ++col) {
                int id = board.getCell(row, col);

                if (id != 0) {
                    drawBlock(g, row, col, id);
                }
            }
        }
    }

    private void drawFigure(Graphics g) {
        Figure figure = gameState.getCurrentFigure();

        int figureX = gameState.getFigureX();
        int figureY = gameState.getFigureY();

        int id = figure.getId();

        for (int row = 0; row < figure.getHeight(); ++row) {
            for (int col = 0; col < figure.getWidth(); ++col) {

                if (figure.isOccupied(row, col)) {
                    int boardRow = figureY + row;
                    int boardCol = figureX + col;

                    drawBlock(g, boardRow, boardCol, id);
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
