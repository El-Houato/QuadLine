package com.controller;

import com.util.Observer;
import com.util.Observable;

import com.model.GameStatel;

public class GameController implements Observer {
    private GameStatel model;

    public GameController(GameStatel model) {

        this.model = model;
        this.model.addObserver(this);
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
        if (o instanceof GameStatel) {
            
        }
    }
}
