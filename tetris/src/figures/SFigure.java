package figures;

public class SFigure extends Figure {
    public static final int ID = 4;

    public SFigure() {
        super(new int[][] {
                {0, ID, ID},
                {ID, ID, 0}
        });
    }

    private SFigure(int[][] shape) {
        super(shape);
    }

    @Override
    protected Figure createWithShape(int[][] shape) {
        return new SFigure(shape);
    }

    @Override
    public int getId() {
        return ID;
    }
}
