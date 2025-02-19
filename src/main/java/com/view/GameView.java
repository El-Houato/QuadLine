package com.view;

import com.util.Observable;
import com.util.Observer;

import com.model.GameModel;

public class GameView extends Observable implements Observer {
    private GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        model.addObserver(this);
    }

    public void update(Observable o, Object arg, String action) {
        if (o instanceof GameModel) {
            GameModel model = (GameModel) o;

            if (arg instanceof String) {
                arg = (String) arg;

                System.out.println("GameView updated: " + action + " - " + arg);
            }
        }
    }
}
