package ui;

import game.GameState;

import javax.swing.JPanel;
import java.awt.BorderLayout;

public class GamePanel extends JPanel {
    public GamePanel(GameState gameState, int highScore) {
        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);

        add(new ScorePanel(gameState.getGameScore(), highScore), BorderLayout.WEST);
        add(new BoardPanel(gameState), BorderLayout.CENTER);
    }
}
