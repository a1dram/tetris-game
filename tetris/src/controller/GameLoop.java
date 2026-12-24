package controller;

import game.GameState;

import javax.swing.SwingUtilities;
import java.lang.reflect.InvocationTargetException;

public class GameLoop implements Runnable {
    private static final int FALL_DELAY = 500;

    private final Runnable tick;
    private final Thread thread;

    public GameLoop(Runnable tick) {
        this.tick = tick;

        thread = new Thread(this, "GameLoop");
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
                Thread.sleep(FALL_DELAY);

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
