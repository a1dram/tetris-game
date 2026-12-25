package ui;

import javax.swing.JButton;
import javax.swing.KeyStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

class MenuButton extends JButton {
    private static final Color SECONDARY = new Color(0x2A3038);
    private static final Color HOVER = Theme.DIVIDER;
    private static final Color PRIMARY_HOVER = new Color(0x57BEFF);
    private final boolean primary;

    MenuButton(String text, boolean primary, Runnable action) {
        super(text);
        this.primary = primary;
        setForeground(primary ? new Color(0x090B0E) : Theme.TEXT);

        setFont(Theme.TITLE_FONT.deriveFont(primary ? 21f : 19f));
        setOpaque(false);
        setPreferredSize(new Dimension(288, 54));
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        // пробел оставляем для рывка в игре
        getInputMap().put(KeyStroke.getKeyStroke("SPACE"), "none");
        getInputMap().put(KeyStroke.getKeyStroke("released SPACE"), "none");
        getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "pressed");
        getInputMap().put(KeyStroke.getKeyStroke("released ENTER"), "released");
        addActionListener(e -> action.run());
    }

    @Override
    protected void paintComponent(Graphics g) {
        boolean active = getModel().isRollover() || hasFocus();
        Color background = primary ? Theme.ACCENT : SECONDARY;

        if (active) {
            background = primary ? PRIMARY_HOVER : HOVER;
        }
        if (getModel().isPressed()) {
            background = Theme.SECONDARY_TEXT;
        }

        g.setColor(background);
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
        super.paintComponent(g);
    }
}
