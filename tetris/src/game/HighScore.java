package game;

import storage.Storage;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HighScore implements AutoCloseable {
    private final Storage<Integer> storage;
    // Один поток выполняет записи в порядке поступления.
    private final ExecutorService writer = Executors.newSingleThreadExecutor();
    private int value;
    private boolean canSave = true;

    public HighScore(Storage<Integer> storage) {
        this.storage = storage;
        try {
            value = storage.load();
        } catch (IOException e) {
            // Если файл недоступен, прежний рекорд неизвестен.
            // Не перезаписываем его меньшим значением в этой сессии.
            canSave = false;
            System.err.println("Не удалось прочитать рекорд. " + e.getMessage());
        }
    }

    public int getValue() {
        return value;
    }

    public void update(int score) {
        if (score <= value) {
            return;
        }

        value = score;
        if (canSave) {
            // Лямбда запоминает число именно на момент вызова update.
            writer.execute(() -> {
                try {
                    storage.save(score);
                } catch (IOException e) {
                    System.err.println("Не удалось сохранить рекорд. " + e.getMessage());
                }
            });
        }
    }

    @Override
    public void close() {
        // Уже поставленные в очередь записи завершатся после закрытия окна.
        writer.shutdown();
    }
}
