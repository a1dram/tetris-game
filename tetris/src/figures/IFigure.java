package figures;

public class IFigure extends Figure {
    public static final int ID = 1;

    public IFigure() {
        super(new int[][] {
                {ID, ID, ID, ID}
        });
    }

    @Override
    public int getId() {
        return ID;
    }
}
