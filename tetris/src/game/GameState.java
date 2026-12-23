package game;

import figures.*;

public class GameState {
    private final Board board;

    private Figure currentFigure;
    private int figureX;
    private int figureY;

    public GameState() {
        board = new Board();

        currentFigure = new OFigure();

        figureX = (Board.COLS - currentFigure.getWidth()) / 2;
        figureY = 0;
    }

    public Board getBoard() {
        return board;
    }

    public Figure getCurrentFigure() {
        return currentFigure;
    }

    public int getFigureX() {
        return figureX;
    }

    public int getFigureY() {
        return figureY;
    }
}
