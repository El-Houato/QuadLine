package com.model;

import com.util.Observable;

public class GameModel extends Observable {
    private String state;

    public GameModel() {
        
    }

    public void setState(String newState) {
        this.state = newState;
        notifyObservers(this, newState, "state_changed");
    }

    public void update() {
        notifyObservers(this, null, "update");
    }

    public String getState() {
        return state;
    }
}
