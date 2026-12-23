package ui;

import javax.swing.JFrame;
import java.awt.Color;

import game.Board;
import java.awt.GridBagLayout;

public class GameFrame extends JFrame {
    public GameFrame() {
        setTitle("Тетрис");
        setSize(850, 760);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(10, 17, 35));

        Board board = new Board();
        BoardPanel boardPanel = new BoardPanel(board);

        setLayout(new GridBagLayout());
        add(boardPanel);
    }
}
