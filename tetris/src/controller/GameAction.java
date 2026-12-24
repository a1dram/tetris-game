package controller;

public class GameAction {
    @FunctionalInterface
    public interface GameAction {

        boolean execute();
    }
}
