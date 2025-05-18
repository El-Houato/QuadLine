package com.controller;

import com.util.Observer;
import com.util.sound.SoundManager;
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

        this.gameModel = gameModel;

        this.menuController = menuController;
        this.gameView.getMenuBar().addObserver(this.menuController);
        this.gameView.getMenuBar().addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("EXECUTE")) {
            Point coords = (Point) arg;
            int x = coords.x;
            int y = coords.y;

            this.gameModel.execute(y, x);

            // Notifie la vue pour qu'elle se mette à jour
            this.gameView.repaint();
        }
        if (action.equals("LOAD_LEVEL") && arg instanceof Level) {
            Level level = (Level) arg;
            this.gameView.setLevelView(level, this);
            this.gameView.repaint();
            this.menuController.showInGame();
            SoundManager.playMusic();
        }

        if (action.equals("GAME_WON")) {
            this.menuController.showVictoryPopup();

            // TODO : Vider les piles de l'UndoRedo
            // this.gameEngine.getLevel().emptyRedo();
            // this.gameEngine.getLevel().emptyUndo();
        }

        if (action.equals("HINT")) {
            System.out.println("HINTING");
            this.gameModel.askHint();
        }

        if (action.equals("HINT_FOUND")) {
            this.gameView.rerender();
        }

        if (action.equals("LEVEL_RESET")) {
            this.gameView.repaint();
        }

    }

    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }
}
