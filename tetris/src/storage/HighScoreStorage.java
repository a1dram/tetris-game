package storage;

import java.io.IOException;
import java.nio.charset.MalformedInputException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

// В обобщениях используем класс Integer, поскольку int — примитив.
public class HighScoreStorage implements Storage<Integer> {
    private final Path file;

    public HighScoreStorage(Path file) {
        this.file = file.toAbsolutePath();
    }

    @Override
    public Integer load() throws IOException {
        try {
            // strip убирает пробелы и перевод строки по краям.
            String text = Files.readString(file).strip();
            return Math.max(0, Integer.parseInt(text));
        } catch (NoSuchFileException e) {
            return 0;
        } catch (NumberFormatException | MalformedInputException e) {
            System.err.println("Некорректный файл рекорда " + file);
            return 0;
        }
    }

    @Override
    public void save(Integer value) throws IOException {
        if (value == null || value < 0) {
            throw new IllegalArgumentException("Некорректный рекорд");
        }

        Path directory = file.getParent();
        Files.createDirectories(directory);

        // Сначала полностью записываем новое число в отдельный файл.
        Path temp = Files.createTempFile(directory, "score-", ".tmp");
        try {
            Files.writeString(temp, value.toString());
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            // При ошибке записи удаляем оставшийся временный файл.
            Files.deleteIfExists(temp);
        }
    }
}
