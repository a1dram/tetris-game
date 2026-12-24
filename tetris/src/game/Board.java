package game;

import figures.Figure;

public class Board {
    public static final int ROWS = 20;
    public static final int COLS = 10;

    private final int[][] cells;

    public Board() {
        cells = new int[ROWS][COLS];
    }

    public int getCell(int row, int col) {
        return cells[row][col];
    }

    public boolean canPlace(Figure figure, int x, int y) {
        for (int row = 0; row < figure.getHeight(); ++row) {
            for (int col = 0; col < figure.getWidth(); ++col) {

                if (!figure.isOccupied(row, col)) {
                    continue;
                }

                int boardRow = y + row;
                int boardCol = x + col;

                if (boardCol < 0 || boardCol >= COLS ||
                    boardRow < 0 || boardRow >= ROWS) {
                    return  false;
                }

                if (getCell(boardRow, boardCol) != 0) {
                    return false;
                }
            }
        }

        return true;
    }

    void placeFigure(Figure figure, int x, int y) {
        if (!canPlace(figure, x, y)) {
            throw new IllegalArgumentException(
                    "Невозможно разместить фигуру"
            );
        }

        int id = figure.getId();

        for (int row = 0; row < figure.getHeight(); ++row) {
            for (int col = 0; col < figure.getWidth(); ++col) {
                if (figure.isOccupied(row, col)) {
                    int boardRow = y + row;
                    int boardCol = x + col;

                    cells[boardRow][boardCol] = id;
                }
            }
        }
    }

    private boolean isRowFull(int row) {
        for (int col = 0; col < COLS; ++col) {
            if (cells[row][col] == 0) {
                return false;
            }
        }
        return true;
    }

    public void setCell(int row, int col, int value) {
        cells[row][col] = value;
    }
}
