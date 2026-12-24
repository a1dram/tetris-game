package figures;

public class ZFigure extends Figure {
    public static final int ID = 5;

    public ZFigure() {
        super(new int[][] {
                {ID, ID, 0},
                {0, ID, ID}
        });
    }

    private ZFigure(int[][] shape) {
        super(shape);
    }

    @Override
    protected Figure createWithShape(int[][] shape) {
        return new ZFigure(shape);
    }

    @Override
    public int getId() {
        return ID;
    }
}
