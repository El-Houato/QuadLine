package com.model;

import com.util.Observer;
import com.util.Observable;

import com.util.Verbose;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.ui.LoadingScreen;
import com.view.ui.VictoryPopup;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

import com.GameEngine.GameState;
import com.LevelManager;
import com.core.Level;

public class GameModel implements Observer, Observable, Verbose {
	private Level currentLevel;

	private final List<Observer> observers = new ArrayList<>();

	public GameModel() {
		this.currentLevel = null;
	}

	// Observer interface
	public void update(Observable o, Object arg, String action) {
		if (o instanceof Level) {

			// this.log("Update from {Level}");
		}
	}

	public void execute(int y, int x) {
		this.currentLevel.execute(y, x);
	}

	public void loadLevel(int levelNumber) {
		// Création et affichage de l'écran de chargement
		LoadingScreen loadingScreen = new LoadingScreen();
		this.manager.addToMainPanel(loadingScreen, "LOADING_SCREEN");
		this.manager.showScene(GameState.LOADING_SCREEN);

		new SwingWorker<Void, Integer>() {
			@Override
			protected Void doInBackground() throws Exception {
				// Étape 1: Préparation (10%)
				publish(10);
				SoundManager.stop();
				SoundManager.playSoundEffect(SoundEffect.GAME_START_SOUND_EFFECT);
				gameEngine.getNavigationView().setVisible(false);

				// Étape 2: Chargement du niveau (30%)
				publish(30);
				gameEngine.setCurrentLevelNumber(levelNumber); // ! A QUOI CA SERT?

				gameModel.setLevel(LevelManager.loadLevel(levelNumber));

				// Étape 3: Initialisation de l'affichage (20%)
				publish(50);

				gameModel.getLevel().addObserver(gameEngine.getMenuController()); // ! Même chose si je mets this?
				LevelDisplay levelDisplay = new LevelDisplay(gameModel.getLevel());
				gameEngine.setLevelDisplay(levelDisplay);

				// Étape 4: Configuration des observateurs (10%)
				publish(60);
				levelDisplay.getMenuBar().addObserver(gameEngine.getMenuController());
				levelDisplay.addObserver(gameEngine.getMenuController());
				levelDisplay.getLevelView().addObserver(gameModel);

				// Étape 5: Ajout à l'interface (10%)
				publish(70);
				manager.addToMainPanel(levelDisplay, GameState.IN_GAME.toString());

				// Étape 6: Mise à jour de l'état (10%)
				publish(90);
				manager.prevGameState = manager.gameState;
				manager.gameState = GameState.IN_GAME;

				// Terminé !
				publish(100);
				return null;
			}

			@Override
			protected void process(List<Integer> chunks) {
				// Met à jour la progression avec la dernière valeur
				int progress = chunks.get(chunks.size() - 1);
				loadingScreen.setProgress(progress);
			}

			@Override
			protected void done() {
				try {
					get(); // Vérifie les erreurs
					manager.showScene(GameState.IN_GAME);
					SoundManager.playMusic();
				} catch (Exception e) {
					e.printStackTrace();
					JOptionPane.showMessageDialog(
							null,
							"Erreur de chargement du niveau : " + e.getMessage(),
							"Erreur",
							JOptionPane.ERROR_MESSAGE);
					manager.showScene(GameState.TITLE_SCREEN);
					gameEngine.getNavigationView().setVisible(true); // Réaffiche la navigation
				}
			}
		}.execute();
	}

	public void winPopUp() {
        SwingUtilities.invokeLater(() -> {
            VictoryPopup popup = new VictoryPopup(manager);
            SoundManager.stop();
            SoundManager.playSoundEffect(SoundEffect.WIN_SOUND_EFFECT);
            popup.setRetryAction(e -> {

                LevelManager.reloadCurrentLevel();
                SoundManager.playMusic();
                this.gameEngine.getLevelDisplay().repaint();
                popup.dispose();
            });
            popup.setMenuAction(e -> {
                manager.showScene(GameState.TITLE_SCREEN);
                manager.gameState = GameState.TITLE_SCREEN;
                if (!gameEngine.getNavigationView().isVisible()) {
                    gameEngine.getNavigationView().setVisible(true);
                }
                popup.dispose();
            });
            popup.setVisible(true);

            // TODO : Vider les piles de l'UndoRedo
            // this.gameEngine.getLevel().emptyRedo();
            // this.gameEngine.getLevel().emptyUndo();
        });
    }

	public void setLevel(Level level) {
		this.currentLevel = level;
	}

	public Level getLevel() {
		return currentLevel;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}
