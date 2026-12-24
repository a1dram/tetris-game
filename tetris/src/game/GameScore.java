package game;

public class GameScore {
    private static final int INITIAL_LINES = 4;
    private static final int MAX_LINES_PER_LEVEL = 10;

    private static final int[] POINTS = {
            0, 100, 300, 500, 800
    };

    private int score;
    private int lines;
    private int level = 1;
    private int levelLines;

    void addLines(int clearedLines) {
        if (clearedLines < 0 || clearedLines >= POINTS.length) {
            throw new IllegalArgumentException(
                    "Некорректное кол-во линий: " + clearedLines
            );
        }

        score += POINTS[clearedLines] * level;
        lines += clearedLines;
        levelLines += clearedLines;

        while (levelLines >= getRequiredLines()) {
            levelLines -= getRequiredLines();
            level++;
        }
    }

    public int getScore() {
        return score;
    }

    public int getLines() {
        return lines;
    }

    public int getLevel() {
        return level;
    }

    public int getLevelLines() {
        return levelLines;
    }

    public int getRequiredLines() {
        return Math.min(INITIAL_LINES + level - 1, MAX_LINES_PER_LEVEL);
    }

}
