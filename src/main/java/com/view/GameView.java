package com.view;

import com.model.GameModel;
import com.util.Observable;
import com.util.Observer;

public class GameView implements Observer {
    private GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        model.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (o instanceof GameModel) {
            System.out.println("GameView updated: " + action + " - " + arg);
        }
        update();
    }

    public void update() {
        // Mise à jour de l'affichage en fonction du modèle
    }
}
