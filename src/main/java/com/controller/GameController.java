package com.controller;

import com.util.Observer;
import com.util.Observable;

import com.model.GameModel;

public class GameController implements Observer {
    private GameModel model;

    public GameController(GameModel model) {
        this.model = model;
        this.model.addObserver(this);
    }

    public void setState(String newState) {
        this.model.setState(newState);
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
            System.out.println("GameController updated from GameModel: " + action);
        }
    }
}
