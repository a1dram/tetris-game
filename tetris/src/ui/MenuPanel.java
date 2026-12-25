package ui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

class MenuPanel extends JPanel {
    private final GridBagConstraints constraints = new GridBagConstraints();
    private MenuButton firstButton;

    MenuPanel(String title) {
        setLayout(new GridBagLayout());
        setBackground(Theme.BACKGROUND);
        constraints.gridx = 0;

        JPanel stripe = new JPanel(new GridLayout(1, 7, 5, 0));
        stripe.setOpaque(false);
        for (int id = 1; id <= 7; ++id) {
            JPanel block = new JPanel();
            block.setPreferredSize(new Dimension(17, 9));
            block.setBackground(FigureColors.getColor(id));
            stripe.add(block);
        }

        constraints.insets = new Insets(0, 0, 25, 0);
        add(stripe, constraints);
        JLabel heading = new JLabel(title);
        heading.setFont(Theme.SCORE_FONT.deriveFont(46f));
        heading.setForeground(Theme.TEXT);
        constraints.insets = new Insets(0, 0, 15, 0);
        add(heading, constraints);
    }

    private JPanel createStat(String title, String value) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints cell = new GridBagConstraints();
        cell.gridx = 0;
        JLabel label = new JLabel(title);
        label.setForeground(Theme.SECONDARY_TEXT);
        label.setFont(Theme.TITLE_FONT);
        panel.add(label, cell);

        JLabel number = new JLabel(value);
        number.setForeground(Theme.TEXT);
        number.setFont(Theme.SCORE_FONT.deriveFont(38f));
        cell.insets = new Insets(4, 0, 0, 0);
        panel.add(number, cell);
        return panel;
    }

    void addStat(String title, String value) {
        constraints.insets = new Insets(0, 0, 22, 0);
        add(createStat(title, value), constraints);
    }

    void addResults(String score, String record) {
        JPanel results = new JPanel(new GridBagLayout());
        results.setOpaque(false);
        JPanel left = createStat("СЧЁТ", score);
        JPanel right = createStat("РЕКОРД", record);

        // равные колонки сохраняют разделитель по центру при разной длине чисел
        int width = Math.max(left.getPreferredSize().width, right.getPreferredSize().width);
        Dimension size = new Dimension(Math.max(142, width + 24), left.getPreferredSize().height);
        left.setPreferredSize(size);
        right.setPreferredSize(size);
        results.add(left);

        JPanel divider = new JPanel();
        divider.setBackground(Theme.DIVIDER);
        divider.setPreferredSize(new Dimension(2, 36));
        GridBagConstraints line = new GridBagConstraints();
        line.insets = new Insets(20, 0, 0, 0);
        results.add(divider, line);
        results.add(right);

        constraints.insets = new Insets(0, 0, 22, 0);
        add(results, constraints);
    }

    void addButton(String text, Runnable action) {
        MenuButton button = new MenuButton(text, firstButton == null, action);
        if (firstButton == null) {
            firstButton = button;
        }

        constraints.insets = new Insets(6, 0, 6, 0);
        add(button, constraints);
    }

    void focusFirstButton() {
        firstButton.requestFocusInWindow();
    }
}
