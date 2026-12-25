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
        add(createRightPanel(gameState), BorderLayout.EAST);
    }

    private JPanel createRightPanel(GameState gameState) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        panel.add(new NextFigurePanel(gameState), BorderLayout.NORTH);
        panel.add(new ControlsPanel(), BorderLayout.CENTER);

        return panel;
    }
}
