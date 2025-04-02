package com.controller;

import com.util.Observer;
import com.util.Observable;
import com.view.LevelDisplay;
import com.view.ui.VictoryPopup;

import javax.swing.SwingUtilities;

import com.GameEngine.GameState;
import com.GameEngine;
import com.SceneManager;
import com.core.LevelManager;
import com.model.GameModel;

public class GameController implements Observer {
    private GameEngine gameEngine;
    private GameModel model;
    private SceneManager manager;

    public GameController(GameModel model, GameEngine gameEngine) {
        this.model = model;
        this.gameEngine = gameEngine;
        this.manager = gameEngine.getSceneManager();
        this.model.addObserver(this);
    }

    public void setState(String newState) {
        this.model.setState(newState);

        if (newState.equals("Running")) {

        }
    }

    public void updateGame(float deltaTime) {
        // Logique de mise à jour du jeu (mouvements, animations, etc.)
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("GAME_FINISHED")) {
            System.out.println("appeler");
            SwingUtilities.invokeLater(() -> {
                VictoryPopup popup = new VictoryPopup(manager);
                popup.setRetryAction(e -> {
                    reloadCurrentLevel();
                    popup.dispose();
                });
                popup.setMenuAction(e -> {
                    manager.showScene(GameState.TITLE_SCREEN); // On demande au SceneManager de gérer le retour
                    manager.gameState = GameState.TITLE_SCREEN;

                    if (!manager.getNavigationView().isVisible()) {
                        manager.getNavigationView().setVisible(true);
                    }
                    popup.dispose();
                });
                popup.setVisible(true);
            });
        }
    }

    public void reloadCurrentLevel() {
        int currentLevelNumber = gameEngine.getCurrentLevelNumber();

        gameEngine.setLevel(LevelManager.loadLevel(currentLevelNumber));
        gameEngine.setLevelDisplay(new LevelDisplay(gameEngine.getLevel()));
        this.gameEngine.getLevelDisplay().getMenuBar().addObserver(this.gameEngine.getMenuController());
        this.gameEngine.getLevelDisplay().addObserver(this.gameEngine.getMenuController());

        manager.addToMainPanel(gameEngine.getLevelDisplay(), GameState.IN_GAME.toString());
        manager.showScene(GameState.IN_GAME);
        manager.setComponentVisible(manager.getNavigationView(), false);
    }
}
