package figures;

public class ZFigure extends Figure {
    private static final int ID = 5;

    public ZFigure() {
        super(new int[][] {
                {ID, ID, 0},
                {0, ID, ID}
        });
    }

    @Override
    public int getId() {
        return ID;
    }
}
