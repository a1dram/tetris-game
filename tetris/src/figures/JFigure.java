package figures;

public class JFigure extends Figure {
    private static final int ID = 6;

    public JFigure() {
        super(new int[][] {
                {0, ID},
                {0, ID},
                {ID, ID}
        });
    }

    @Override
    public int getId() {
        return ID;
    }
}
