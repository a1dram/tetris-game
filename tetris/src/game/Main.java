package game;

import storage.HighScoreStorage;
import ui.GameFrame;

import javax.swing.SwingUtilities;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path directory = Path.of("tetris", "src", "storage");
        if (!Files.isDirectory(directory)) {
            directory = Path.of("src", "storage");
        }
        if (!Files.isDirectory(directory)) {
            directory = Path.of("storage");
        }

        // Читаем рекорд до запуска интерфейса, вне EDT.
        Path file = directory.resolve("highscore.txt");
        HighScore highScore = new HighScore(new HighScoreStorage(file));

        SwingUtilities.invokeLater(() -> {
            GameFrame frame = new GameFrame(highScore);

            frame.setVisible(true);
        });
    }
}