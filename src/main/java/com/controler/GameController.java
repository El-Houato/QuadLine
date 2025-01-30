package com.controler;

import com.util.Observer;
import com.util.Observable;

import com.model.GameModel;

public class GameController implements Observer {
    private GameModel model;

    public GameController(GameModel model) {
        this.model = model;
    }

    public void update() {
        model.update();
    }

    public void update(Observable o, Object arg, String action) {
        if (o instanceof GameModel) {
            System.out.println("GameController updated: " + action);
        }
    }
}
