package figures;

public class OFigure extends Figure {
    private static final int ID = 2;

    public OFigure() {
        super(new int[][] {
                {ID, ID},
                {ID, ID}
        });
    }

    @Override
    public int getId() {
        return ID;
    }
}
