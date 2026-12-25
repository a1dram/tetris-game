package ui;

import controller.GameLoop;
import controller.KeyboardController;
import game.GameState;
import game.HighScore;

import javax.swing.AbstractAction;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.text.NumberFormat;
import java.util.Locale;

class GameScreens extends JPanel {
    private enum Screen {
        MENU, GAME, PAUSE, GAME_OVER
    }

    private final CardLayout cards = new CardLayout();
    private final GameLoop gameLoop = new GameLoop(this::onGameTick);
    private final NumberFormat format = NumberFormat.getIntegerInstance(
            Locale.forLanguageTag("ru-RU")
    );
    private final Runnable exit;

    private Screen screen;
    private MenuPanel menuPanel;
    private GamePanel gamePanel;
    private GameState gameState;
    private final HighScore highScore;

    GameScreens(HighScore highScore, Runnable exit) {
        this.highScore = highScore;
        this.exit = exit;
        setLayout(cards);
        setBackground(Theme.BACKGROUND);
        setupPauseKey();
        showMenu();
    }

    private void showMenu() {
        MenuPanel menu = new MenuPanel("ТЕТРИС");
        menu.addStat("РЕКОРД", format.format(highScore.getValue()));
        menu.addButton("Начать игру", this::startGame);
        menu.addButton("Выйти", exit);
        showScreen(Screen.MENU, menu);
    }

    private void showScreen(Screen next, MenuPanel menu) {
        gameLoop.stop();
        screen = next;

        if (menuPanel != null) {
            remove(menuPanel);
        }

        menuPanel = menu;
        add(menuPanel, next.name());
        cards.show(this, next.name());
        revalidate();
        repaint();
        menuPanel.focusFirstButton();
    }

    private void startGame() {
        if (gamePanel != null) {
            remove(gamePanel);
        }

        gameState = new GameState();
        gamePanel = new GamePanel(gameState, highScore.getValue());
        gamePanel.setFocusable(true);

        KeyboardController keyboard = new KeyboardController(
                gameState, gamePanel, this::refreshGame
        );
        keyboard.setupKeyBindings();

        add(gamePanel, Screen.GAME.name());
        showGame();
    }

    private void showGame() {
        screen = Screen.GAME;
        cards.show(this, screen.name());
        revalidate();
        repaint();
        gamePanel.requestFocusInWindow();
        gameLoop.updateSpeed(gameState.getGameScore().getLevel());
        gameLoop.start();
    }

    private void onGameTick() {
        if (screen == Screen.GAME) {
            gameState.tick();
            refreshGame();
        }
    }

    private void refreshGame() {
        int score = gameState.getGameScore().getScore();
        highScore.update(score);

        if (gameState.isGameOver()) {
            showGameOver();
            return;
        }

        gameLoop.updateSpeed(gameState.getGameScore().getLevel());
        gamePanel.repaint();
    }

    private void showGameOver() {
        int score = gameState.getGameScore().getScore();
        MenuPanel menu = new MenuPanel("ИГРА ОКОНЧЕНА");
        menu.addResults(format.format(score), format.format(highScore.getValue()));
        menu.addButton("Сыграть ещё", this::startGame);
        menu.addButton("В главное меню", this::showMenu);
        showScreen(Screen.GAME_OVER, menu);
    }

    private void setupPauseKey() {
        KeyStroke escape = KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0, true);
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(escape, "pause");
        getActionMap().put("pause", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (screen == Screen.GAME) {
                    showPause();
                } else if (screen == Screen.PAUSE) {
                    showGame();
                }
            }
        });
    }

    private void showPause() {
        int score = gameState.getGameScore().getScore();
        MenuPanel menu = new MenuPanel("ПАУЗА");
        menu.addStat("СЧЁТ", format.format(score));
        menu.addButton("Продолжить", this::showGame);
        menu.addButton("Начать заново", this::startGame);
        menu.addButton("В главное меню", this::showMenu);
        showScreen(Screen.PAUSE, menu);
    }

    void stop() {
        gameLoop.stop();
    }
}
