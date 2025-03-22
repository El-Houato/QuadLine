package com.view;

import com.util.Verbose;

import com.util.Observable;
import com.util.Observer;

import com.model.GameModel;

public class GameView implements Observer, Observable, Verbose {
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

                this.log("GameView updated: " + action + " - " + arg);
            }
        }
    }
}
