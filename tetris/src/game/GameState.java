package game;

import figures.*;

public class GameState {
    private final Board board;

    private final Figure currentFigure;
    private int figureX;
    private int figureY;

    public GameState() {
        board = new Board();

        currentFigure = new OFigure();

        figureX = (Board.COLS - currentFigure.getWidth()) / 2;
        figureY = 0;
    }

    private boolean tryMove(int dx, int dy) {
        int newX = figureX + dx;
        int newY = figureY + dy;

        if (!board.canPlace(currentFigure, newX, newY)) {
            return false;
        }

        figureX = newX;
        figureY = newY;

        return true;
    }

    public boolean moveLeft() {
        return tryMove(-1, 0);
    }

    public boolean moveRight() {
        return tryMove(1, 0);
    }

    public boolean moveDown() {
        return tryMove(0, 1);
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
