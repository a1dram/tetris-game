package game;

import figures.Figure;

import java.util.Arrays;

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

    // удаление всех полных строк в поле
    int clearFullRows() {
        int writeRow = ROWS - 1;
        int clearedRows = 0;

        for (int readRow = ROWS - 1; readRow >= 0; --readRow) {
            if (isRowFull(readRow)) {
                ++clearedRows;
                continue;
            }

            // перенос строки ниже если удалили сверху
            if (readRow != writeRow) {
                System.arraycopy(
                        cells[readRow], 0,
                        cells[writeRow], 0,
                        COLS
                );
            }

            --writeRow;
        }

        // зануляем верхние строки
        for (int row = 0; row <= writeRow; ++row) {
            Arrays.fill(cells[row], 0);
        }

        return clearedRows;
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
