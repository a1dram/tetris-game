package ui;

import javax.swing.JFrame;
import java.awt.Color;

import game.GameState;
import java.awt.GridBagLayout;

import controller.KeyboardController;

public class GameFrame extends JFrame {
    public GameFrame() {
        setTitle("Тетрис");
        setSize(850, 760);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(10, 17, 35));

        setLayout(new GridBagLayout());

        GameState gameState = new GameState();
        BoardPanel boardPanel = new BoardPanel(gameState);

        KeyboardController keyboardController =
                new KeyboardController(gameState, boardPanel);
        keyboardController.setupKeyBindings();

        add(boardPanel);
    }
}
