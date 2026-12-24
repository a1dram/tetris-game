package ui;

import controller.GameLoop;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import java.awt.Color;

import game.Board;
import game.GameState;
import java.awt.GridBagLayout;

import controller.KeyboardController;

public class GameFrame extends JFrame {
    private static final int WINDOW_WIDTH = 850;
    private static final int WINDOW_HEIGHT = 760;

    private static final Color BACKGROUND_COLOR =
            new Color(10, 17, 35);

    private final GameState gameState;
    private final BoardPanel boardPanel;
    private final GameLoop gameLoop;

    public GameFrame() {
        setTitle("Тетрис");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(BACKGROUND_COLOR);

        setLayout(new GridBagLayout());

        gameState = new GameState();
        boardPanel = new BoardPanel(gameState);

        KeyboardController keyboardController =
                new KeyboardController(gameState, boardPanel, this::refreshGame);
        keyboardController.setupKeyBindings();

        add(boardPanel);

//        gameLoop = new GameLoop(() -> {
//            gameState.tick();
//            boardPanel.repaint();
//        });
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

        boardPanel.repaint();
    }
}
