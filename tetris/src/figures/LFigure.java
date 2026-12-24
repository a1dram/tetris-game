package figures;

public class LFigure extends Figure {
    public static final int ID = 7;

    public LFigure() {
        super(new int[][] {
                {ID, 0},
                {ID, 0},
                {ID, ID}
        });
    }

    private LFigure(int[][] shape) {
        super(shape);
    }

    @Override
    protected Figure createWithShape(int[][] shape) {
        return new LFigure(shape);
    }

    @Override
    public int getId() {
        return ID;
    }
}
