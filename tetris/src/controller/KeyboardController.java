package controller;

import game.GameState;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class KeyboardController {
    private final GameState gameState;
    private final JComponent component;
    private final Runnable onStateChanged;

    public KeyboardController(GameState gameState,
                              JComponent component,
                              Runnable onStateChanged) {
        this.gameState = gameState;
        this.component = component;
        this.onStateChanged = onStateChanged;
    }

    public void setupKeyBindings() {
        bindKey(KeyEvent.VK_LEFT, "moveLeft", gameState::moveLeft);
        bindKey(KeyEvent.VK_RIGHT, "moveRight", gameState::moveRight);
        bindKey(KeyEvent.VK_DOWN, "moveDown", gameState::moveDown);
        bindKey(KeyEvent.VK_UP, "rotate", gameState::rotate);

        bindKey(KeyEvent.VK_A, "moveLeft", gameState::moveLeft);
        bindKey(KeyEvent.VK_D, "moveRight", gameState::moveRight);
        bindKey(KeyEvent.VK_S, "moveDown", gameState::moveDown);
        bindKey(KeyEvent.VK_E, "rotate", gameState::rotate);

        bindKey(KeyEvent.VK_SPACE, "hardDrop", gameState::hardDrop, true);
    }

    private void bindKey(int keyCode, String actionName, GameAction action) {
        bindKey(keyCode, actionName, action, false);
    }

    private void bindKey(int keyCode, String actionName,
                         GameAction action, boolean onRelease) {
        InputMap inputMap = component.getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
        ActionMap actionMap = component.getActionMap();

        KeyStroke keyStroke = KeyStroke.getKeyStroke(keyCode, 0, onRelease);

        inputMap.put(keyStroke, actionName);
        actionMap.put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (action.execute()) {
//                    component.repaint();
                    onStateChanged.run();
                }
            }
        });
    }
}
