package figures;

public class TFigure extends Figure {
    public static final int ID = 3;

    public TFigure() {
        super(new int[][] {
                {ID, ID, ID},
                {0, ID, 0}
        });
    }

    private TFigure(int[][] shape) {
        super(shape);
    }

    @Override
    protected Figure createWithShape(int[][] shape) {
        return new TFigure(shape);
    }

    @Override
    public int getId() {
        return ID;
    }
}
