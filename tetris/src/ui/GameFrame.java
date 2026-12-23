package ui;

import javax.swing.JFrame;
import java.awt.Color;

public class GameFrame extends JFrame {
    public GameFrame() {
        setTitle("Тетрис");
        setSize(850, 760);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(10, 17, 35));


    }
}
