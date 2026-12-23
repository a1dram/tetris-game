package game;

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

    public void setCell(int row, int col, int value) {
        cells[row][col] = value;
    }
}
