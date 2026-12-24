package figures;

public class OFigure extends Figure {
    public static final int ID = 2;

    public OFigure() {
        super(new int[][] {
                {ID, ID},
                {ID, ID}
        });
    }

    private OFigure(int[][] shape) {
        super(shape);
    }

    @Override
    public Figure rotated() {
        return this;
    }

    @Override
    protected Figure createWithShape(int[][] shape) {
        return new OFigure(shape);
    }

    @Override
    public int getId() {
        return ID;
    }
}
