package figures;

public class IFigure extends Figure {
    public static final int ID = 1;

    public IFigure() {
        super(new int[][] {
                {ID, ID, ID, ID}
        });
    }

    private IFigure(int[][] shape) {
        super(shape);
    }

    @Override
    protected Figure createWithShape(int[][] shape) {
        return new IFigure(shape);
    }

    @Override
    public int getId() {
        return ID;
    }
}
