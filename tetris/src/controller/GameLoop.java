package controller;

import game.GameState;

import javax.swing.SwingUtilities;
import java.lang.reflect.InvocationTargetException;

public class GameLoop implements Runnable {
    private static int INITIAL_DELAY = 550;
    private static int MIN_DELAY = 100;
    private static int DELAY_STEP = 50;

    private volatile int fallDelay = INITIAL_DELAY;

    private final Runnable tick;
    private final Thread thread;

    public GameLoop(Runnable tick) {
        this.tick = tick;

        thread = new Thread(this, "GameLoop");
    }

    public void updateSpeed(int level) {
        if (level < 1) {
            throw new IllegalArgumentException(
                    "Уровень должень быть положительным."
            );
        }

        int delay = INITIAL_DELAY - (level - 1) * DELAY_STEP;
        fallDelay = Math.max(MIN_DELAY, delay);
    }

    public void start() {
        thread.start();
    }

    public void stop() {
        thread.interrupt();
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(fallDelay);

                IO.println("Игровой поток: " + Thread.currentThread().getName());

                SwingUtilities.invokeAndWait(tick);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } catch (InvocationTargetException e) {
            throw new IllegalStateException(
                    "Ошибка в GameLoop потоке",
                    e.getCause()
            );
        }
    }
}
