package controller;

import javax.swing.SwingUtilities;
import java.lang.reflect.InvocationTargetException;

public class GameLoop implements Runnable {
    private static final int INITIAL_DELAY = 550;
    private static final int MIN_DELAY = 100;
    private static final int DELAY_STEP = 50;

    private volatile int fallDelay = INITIAL_DELAY;

    private final Runnable tick;
    private volatile Thread thread;

    public GameLoop(Runnable tick) {
        this.tick = tick;
    }

    public void updateSpeed(int level) {
        if (level < 1) {
            throw new IllegalArgumentException(
                    "Уровень должен быть положительным."
            );
        }

        int delay = INITIAL_DELAY - (level - 1) * DELAY_STEP;
        fallDelay = Math.max(MIN_DELAY, delay);
    }

    // запуск и остановка вызываются из EDT
    public void start() {
        if (thread != null) {
            return;
        }

        thread = new Thread(this, "GameLoop");
        thread.start();
    }

    public void stop() {
        Thread previous = thread;
        thread = null;

        if (previous != null) {
            previous.interrupt();
        }
    }

    @Override
    public void run() {
        Thread current = Thread.currentThread();

        try {
            while (current == thread && !current.isInterrupted()) {
                Thread.sleep(fallDelay);

                SwingUtilities.invokeAndWait(() -> {
                    // после паузы старый шаг мог остаться в очереди EDT
                    if (current == thread) {
                        tick.run();
                    }
                });
            }
        } catch (InterruptedException e) {
            current.interrupt();
        } catch (InvocationTargetException e) {
            throw new IllegalStateException(
                    "Ошибка в GameLoop потоке",
                    e.getCause()
            );
        }
    }
}
