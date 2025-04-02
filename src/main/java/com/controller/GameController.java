package com.controller;

import com.util.Observer;
import com.util.sound.SoundManager;
import com.view.InGameMenuBarView;
import com.view.ui.LevelView;
import com.util.Observable;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import com.GameEngine.GameState;
import com.SceneManager;
import com.model.GameModel;

public class GameController implements Observer {
    private GameModel model;

    public GameController(GameModel model) {
        this.model = model;
        this.model.addObserver(this);
    }

    public void setState(String newState) {
        this.model.setState(newState);

        if (newState.equals("Running")) {
        
        }
    }

    @Override
    public void update(Observable o, Object arg, String action){

    }

    public void updateGame(float deltaTime) {
        // Logique de mise à jour du jeu (mouvements, animations, etc.)
    }


    /*//TODO : temporary
    private void showEndGamePopup() {
        SwingUtilities.invokeLater(() -> {
            Object[] options = {"Rejouer", "Retour au menu"};
            int choice = JOptionPane.showOptionDialog(
                view,
                "Bravo, vous avez gagné ! 🎉\nQue voulez-vous faire ?",
                "Victoire",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
            );

            if (choice == JOptionPane.YES_OPTION) {
                restartGame();
            } else {
                goToMenu();
            }
        });
    }

    private void restartGame() {
        System.out.println("Rechargement du niveau...");
        view.reloadLevel(); // Méthode à ajouter dans LevelView
        
    }

    private void goToMenu() {
        System.out.println("Retour au menu...");
        GameState mode = GameState.TITLE_SCREEN;
        if (this.manager.gameState != mode) {
            this.manager.showScene(mode);
            this.manager.gameState = mode;
        }
        if (!this.manager.getNavigationView().isVisible()) {
            this.manager.getNavigationView().setVisible(true);
        }
        SoundManager.playMusic(mode);
    } */

}
