package com.controller;

import com.util.Observer;
import com.util.sound.SoundManager;
import com.view.ui.LevelView;
import com.view.ui.VictoryPopup;
import com.util.Observable;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import com.GameEngine.GameState;
import com.GameEngine;
import com.SceneManager;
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
    public void update(Observable o, Object arg, String action){
        if (action.equals("GAME_FINISHED")) {
            System.out.println("appeler");
            SwingUtilities.invokeLater(() -> new VictoryPopup(manager).setVisible(true));
        }
    }
}
