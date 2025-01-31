package com.model;

import com.util.Observable;

public class GameModel extends Observable {
    private String state;

    public GameModel() {
        
    }

    public void setState(String newState) {
        this.state = newState;
        this.notifyObservers(this, newState, "state_changed");
    }

    public void update(float deltaTime) {
        this.notifyObservers(this, null, "update");
    }

    public String getState() {
        return this.state;
    }
}
