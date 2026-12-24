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

    public boolean moveDown() { return tryMove(0, 1); }

    public boolean rotate() {
        Figure rotatedFigure = currentFigure.rotated();

        if (rotatedFigure == currentFigure) {
            return false;
        }

        // вращение по центру
        int newX = figureX + currentFigure.getWidth() / 2
                - rotatedFigure.getWidth() / 2;
        int newY = figureY + currentFigure.getHeight() / 2
                - rotatedFigure.getHeight() / 2;

        // сдвиг если при повороте выход за границы
        newX = Math.clamp(
                newX, 0, Board.COLS - rotatedFigure.getWidth()
        );
        newY = Math.clamp(
                newY, 0, Board.ROWS - rotatedFigure.getHeight()
        );

        if (!board.canPlace(rotatedFigure, newX, newY)) {
            return false;
        }

        currentFigure = rotatedFigure;
        figureX = newX;
        figureY = newY;

        return true;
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
