package game;

import storage.HighScoreStorage;
import ui.GameFrame;

import javax.swing.SwingUtilities;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        // Читаем рекорд до запуска интерфейса, вне EDT.
        Path file = Path.of(System.getProperty("user.home"), ".tetris", "highscore.txt");
        HighScore highScore = new HighScore(new HighScoreStorage(file));

        SwingUtilities.invokeLater(() -> {
            GameFrame frame = new GameFrame(highScore);

            frame.setVisible(true);
        });
    }
}