package ui;

import game.GameState;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class GamePanel extends JPanel {
    public GamePanel(GameState gameState, int highScore) {
        setLayout(new GridBagLayout());
        setBackground(Theme.BACKGROUND);

        GridBagConstraints side = new GridBagConstraints();
        side.weightx = 1;
        side.fill = GridBagConstraints.VERTICAL;

        add(new ScorePanel(gameState.getGameScore(), highScore), side);
        add(new BoardPanel(gameState));
        add(createRightPanel(gameState), side);
    }

    private JPanel createRightPanel(GameState gameState) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        panel.add(new NextFigurePanel(gameState), BorderLayout.NORTH);
        panel.add(new ControlsPanel(), BorderLayout.CENTER);

        return panel;
    }
}
