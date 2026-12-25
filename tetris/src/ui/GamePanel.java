package ui;

import game.GameState;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class GamePanel extends JPanel {
    private static final Color FRAME_COLOR = new Color(0x606A75);
    private static final int FRAME_WIDTH = 4;

    public GamePanel(GameState gameState, int highScore) {
        setLayout(new GridBagLayout());
        setBackground(Theme.BACKGROUND);

        GridBagConstraints side = new GridBagConstraints();
        side.weightx = 1;
        side.fill = GridBagConstraints.VERTICAL;

        add(new ScorePanel(gameState.getGameScore(), highScore), side);
        add(createBoardPanel(gameState));
        add(createRightPanel(gameState), side);
    }

    private JPanel createBoardPanel(GameState gameState) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createMatteBorder(
                0, FRAME_WIDTH, FRAME_WIDTH, FRAME_WIDTH, FRAME_COLOR
        ));
        panel.add(new BoardPanel(gameState));
        return panel;
    }

    private JPanel createRightPanel(GameState gameState) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        panel.add(new NextFigurePanel(gameState), BorderLayout.NORTH);
        panel.add(new ControlsPanel(), BorderLayout.CENTER);

        return panel;
    }
}
