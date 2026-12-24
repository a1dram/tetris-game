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

    public Figure rotated() {
        int height = getHeight();
        int width = getWidth();

        int[][] rotatedShape = new int[width][height];

        for (int row = 0; row < height; ++row) {
            for (int col = 0; col < width; ++col) {
                rotatedShape[col][height - 1 - row] = shape[row][col];
            }
        }

        return createWithShape(rotatedShape);
    }

    protected abstract Figure createWithShape(int[][] shape);

    public abstract int getId();
}
