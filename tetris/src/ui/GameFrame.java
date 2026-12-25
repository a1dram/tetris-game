package ui;

import controller.GameLoop;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import game.GameState;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import controller.KeyboardController;

public class GameFrame extends JFrame {
    private static final int WINDOW_WIDTH = 850;
    private static final int WINDOW_HEIGHT = 760;

    private final GameState gameState;
    private final GamePanel gamePanel;
    private final GameLoop gameLoop;

    public GameFrame() {
        setTitle("Тетрис");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(Theme.BACKGROUND);

        setLayout(new GridBagLayout());

        gameState = new GameState();
        gamePanel = new GamePanel(gameState, 0);

        KeyboardController keyboardController =
                new KeyboardController(gameState, gamePanel, this::refreshGame);
        keyboardController.setupKeyBindings();

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        add(gamePanel, constraints);

        gameLoop = new GameLoop(this::onGameTick);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                gameLoop.start();
            }

            @Override
            public void windowClosing(WindowEvent e) {
                gameLoop.stop();
            }
        });
    }

    private void onGameTick() {
        if (gameState.isGameOver()) {
            return;
        }

        gameState.tick();
        refreshGame();
    }

    private void refreshGame() {
        int level = gameState.getGameScore().getLevel();
        gameLoop.updateSpeed(level);

        gamePanel.repaint();
    }
}
