package com.controller;

import com.util.Observer;
import com.util.Observable;

import com.model.GameModel;

public class GameController implements Observer {
    private GameModel model;
    private SoundController soundController;

    public GameController(GameModel model, SoundController soundController) {

        this.model = model;
        this.soundController = soundController;
        this.model.addObserver(this);
    }

    public void setState(String newState) {
        this.model.setState(newState);
        if (newState.equals("Running")) {
            this.soundController.playMusicForGameState("TITLE_SCREEN"); // TODO: vérifier si c'est le bon endroit pour
                                                                        // lancer la musique
        }
    }

    // Controller logic
    public void update(float deltaTime) {
        this.model.update(deltaTime);
    }

    public void update(Observable o, Object arg, String action) {
        if (o instanceof GameModel) {
            System.out.println("GameController updated: " + action);
        }
    }
}
