package com.controller;

import com.util.Observer;
import com.view.GameView;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import com.core.Level;
import com.model.GameModel;
import com.util.Observable;

public class GameController implements Observer, Observable {

    private GameView gameView;
    private GameModel gameModel;

    private MenuController menuController;

    private final List<Observer> observers = new ArrayList<>();

    public GameController(GameModel gameModel, GameView gameView, MenuController menuController) {
        this.gameView = gameView;
        this.gameView.addObserver(this);

        this.gameModel = gameModel;

        this.menuController = menuController;
        this.gameView.getMenuBar().addObserver(this.menuController);
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        System.out.println("YOLOOOOOOOOO");
        if (action.equals("EXECUTE")) {
            Point coords = (Point) arg;
            int x = coords.x;
            int y = coords.y;

            // Exécute l'action sur le modèle
            System.out.println("OK" + y + x);
            this.gameModel.execute(y, x);

            // Notifie la vue pour qu'elle se mette à jour
            this.gameView.repaint();
        }
        if (action.equals("LOAD_LEVEL") && arg instanceof Level) {
            Level level = (Level) arg;
            this.gameView.setLevelView(level);
            this.gameView.repaint();
            this.menuController.showInGame();

        }

        if (action.equals("GAME_WON")) {

            this.menuController.showVictoryPopup();

            // TODO : Vider les piles de l'UndoRedo
            // this.gameEngine.getLevel().emptyRedo();
            // this.gameEngine.getLevel().emptyUndo();
        }

    }

    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }
}
