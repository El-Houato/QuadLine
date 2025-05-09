package com.controller;

import com.util.Observer;
import com.view.GameView;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import com.model.GameModel;
import com.util.Observable;

public class GameController implements Observer, Observable {

    private GameView gameView;
    private GameModel gameModel;

    private final List<Observer> observers = new ArrayList<>();

    public GameController(GameModel gameModel, GameView gameView) {
        this.gameView = gameView;
        this.gameView.addObserver(this);

        this.gameModel = gameModel;
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        System.out.println("YOLOOOOOOOOO");
        if (action.equals("EXECUTE") && arg instanceof Point) {
            Point coords = (Point) arg;
            int x = coords.x;
            int y = coords.y;

            // Exécute l'action sur le modèle
            System.out.println("OK" + y + x);
            this.gameModel.execute(y, x);

            // Notifie la vue pour qu'elle se mette à jour
            this.gameView.repaint();
        }

    }

    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }
}
