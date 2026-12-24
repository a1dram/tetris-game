package game;

import figures.Figure;

public class GameState {
    private boolean gameOver;

    private final Board board;
    private final FigureGenerator figureGenerator;
    private final GameScore gameScore;

    private Figure currentFigure;
    private Figure nextFigure;

    private int figureX;
    private int figureY;

    public GameState() {
        board = new Board();
        figureGenerator = new FigureGenerator();
        gameScore = new GameScore();

        nextFigure = figureGenerator.nextFigure();

        spawnFigure();
    }

    private void spawnFigure() {
        currentFigure = nextFigure;
        nextFigure = figureGenerator.nextFigure();

        figureX = (Board.COLS - currentFigure.getWidth()) / 2;
        figureY = 0;

        gameOver = !board.canPlace(
                currentFigure, figureX, figureY
        );
    }

    private boolean tryMove(int dx, int dy) {
        if (gameOver) {
            return false;
        }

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

    public boolean hardDrop() {
        if (gameOver) {
            return false;
        }

        figureY = getLandingY();
        lockFigure();

        return true;
    }

    public int getLandingY() {
        int landingY = figureY;

        while (board.canPlace(currentFigure, figureX, landingY + 1)) {
            landingY++;
        }

        return landingY;
    }

    private void lockFigure() {
        board.placeFigure(currentFigure, figureX, figureY);

        int clearedLines = board.clearFullRows();
        gameScore.addLines(clearedLines);

        spawnFigure();
    }

    public void tick() {
        if (gameOver) {
            return;
        }

        if (!moveDown()) {
            lockFigure();
        }

        IO.println(" Изменения состояния: " + Thread.currentThread().getName());
    };

    public boolean rotate() {
        if (gameOver) {
            return false;
        }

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

    public Figure getNextFigure() {
        return nextFigure;
    }

    public int getFigureX() {
        return figureX;
    }

    public int getFigureY() {
        return figureY;
    }

    public GameScore getGameScore() {
        return gameScore;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
