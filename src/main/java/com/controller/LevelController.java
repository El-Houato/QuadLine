package com.controller;

import com.util.Observer;
import com.view.LevelView;

import java.awt.Point;
import com.model.GameModel;
import com.util.Observable;

public class LevelController implements Observer {

    private LevelView levelView;
    private GameModel gameModel;

    public LevelController(LevelView levelView, GameModel gameModel) {
        this.levelView = levelView;
        this.gameModel = gameModel;
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("EXECUTE") && arg instanceof Point) {
            Point coords = (Point) arg;
            int x = coords.x;
            int y = coords.y;

            // Exécute l'action sur le modèle
            System.out.println("OK" + y + x);
            gameModel.getLevel().execute(y, x);
            

            // Notifie la vue pour qu'elle se mette à jour
            levelView.repaint();
        }
    }
}
