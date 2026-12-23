package figures;

public class LFigure extends Figure {
    private static final int ID = 7;

    public LFigure() {
        super(new int[][] {
                {ID, 0},
                {ID, 0},
                {ID, ID}
        });
    }

    @Override
    public int getId() {
        return ID;
    }
}
