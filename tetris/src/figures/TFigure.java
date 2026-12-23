package figures;

public class TFigure extends Figure {
    private static final int ID = 3;

    public TFigure() {
        super(new int[][] {
                {ID, ID, ID},
                {0, ID, 0}
        });
    }

    @Override
    public int getId() {
        return ID;
    }
}
