package com.controller;

import com.util.Observer;
import com.util.Observable;

import com.model.GameModel;
import com.view.GameView;

public class GameController implements Observer {
    private GameModel model;
    private GameView view;

    public GameController(GameModel model, GameView view) {

        this.model = model;
        this.model.addObserver(this);

        this.view = view;
        this.view.addObserver(this);
    }

    public void setState(String newState) {
        this.model.setState(newState);
        if (newState.equals("Running")) {
        }
    }

    public void startTestLevel() {
        this.model.startTestLevel();
    }

    // Controller logic
    public void update(float deltaTime) {
        this.model.update(deltaTime);
    }

    public void update(Observable o, Object arg, String action) {
        if (o instanceof GameModel) {
            // System.out.println(action);
        }

        if (o instanceof GameView) {

        }
    }
}
