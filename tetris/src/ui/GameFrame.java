package ui;

import game.HighScore;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class GameFrame extends JFrame {
    private static final int WINDOW_WIDTH = 850;
    private static final int WINDOW_HEIGHT = 760;

    public GameFrame(HighScore highScore) {
        setTitle("Тетрис");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(Theme.BACKGROUND);

        setLayout(new GridBagLayout());

        GameScreens screens = new GameScreens(highScore, () ->
                dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING))
        );

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        add(screens, constraints);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                screens.stop();
                highScore.close();
            }
        });
    }
}
