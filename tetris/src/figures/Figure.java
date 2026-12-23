package figures;

public abstract class Figure {
    private final int[][] shape;

    protected Figure(int[][] shape) {
        this.shape = shape;
    }

    public int getWidth() {
        return shape[0].length;
    }

    public int getHeight() {
        return shape.length;
    }

    public int getCell(int row, int col) {
        return shape[row][col];
    }

    public boolean isOccupied(int row, int col) {
        return shape[row][col] != 0;
    }

    public abstract int getId();
}
