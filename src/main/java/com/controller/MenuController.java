package com.controller;

import javax.swing.JButton;

import com.GameEngine;
import com.SceneManager;
import com.GameEngine.GameState;
import com.core.LevelManager;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.LevelDisplay;

/**
 * <h1>MenuController</h1>
 * <p>
 * The <code>MenuController</code> manages the interactions within the menu
 * system of the game.
 * It observes changes in the {@link SceneManager} and reacts accordingly by
 * updating the game scene.
 * </p>
 * <p>
 * This controller listens for scene changes and triggers the appropriate
 * transitions between
 * different game modes.
 * </p>
 * 
 * <h2>Responsibilities:</h2>
 * <ul>
 * <li>Observe changes in the {@link SceneManager} for game mode updates.</li>
 * <li>Change the current scene based on user actions (e.g., selecting a new
 * game mode).</li>
 * </ul>
 * 
 * <h2>Usage:</h2>
 * <p>
 * This class should be instantiated with a reference to a {@link SceneManager}.
 * Once instantiated,
 * it automatically subscribes as an observer to the {@link SceneManager} and
 * can react to scene changes.
 * </p>
 * 
 * @version 2.0
 */
public class MenuController implements Observer {

    private GameEngine gameEngine;
    private SceneManager manager;

    /**
     * <h3>Constructor</h3>
     * <p>
     * Initializes the <code>MenuController</code> and subscribes it as an observer
     * to the
     * provided {@link SceneManager}.
     * </p>
     * <p>
     * This constructor allows the controller to be notified whenever there is a
     * change in the
     * scene or game mode in the {@link SceneManager}.
     * </p>
     * 
     * @param manager The {@link SceneManager} instance that manages game modes and
     *                scene transitions.
     */
    public MenuController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.manager = this.gameEngine.getSceneManager();
    }

    /**
     * <h3>Update</h3>
     * <p>
     * This method is triggered when the observed {@link SceneManager} notifies a
     * change.
     * It is responsible for handling the scene change.
     * </p>
     * <p>
     * If the action is "CHANGE_SCENE", the controller will check the provided
     * argument and
     * change the scene to the appropriate game mode.
     * </p>
     * 
     * @param o      The {@link Observable} object (in this case,
     *               {@link SceneManager}) notifying the change.
     * @param arg    The argument associated with the event (in this case, the
     *               {@link GameState} to apply).
     * @param action The action that triggered the update, such as
     *               {@code "CHANGE_SCENE"}.
     */
    @Override
    public void update(Observable o, Object arg, String action) {
        System.out.println("MenuController: update() appelé avec action = " + action);
        if (action.equals("CHANGE_GAMESTATE")) {
            if (arg instanceof GameState) {
                GameState mode = (GameState) arg;
                if (this.manager.gameState != mode) {
                    if (this.manager.gameState == GameState.SETTINGS_STATE) {
                        SoundManager.playSoundEffect(SoundEffect.CLOSE_SETTINGS_SOUND_EFFECT);
                        SoundManager.resume();
                    }

                    this.manager.prevGameState = this.manager.gameState;
                    this.manager.gameState = mode;
                    this.manager.showScene(mode);
                    SoundManager.playSoundEffect(SoundEffect.CLICK_SOUND_EFFECT);
                    SoundManager.playMusic(SoundManager.GameStateToMusicScene(mode)); // Jouer la musique pour le mode
                                                                                      // de jeu
                }
                if (this.manager.gameState == GameState.IN_GAME
                        || this.manager.gameState == GameState.SETTINGS_STATE
                        || this.manager.gameState == GameState.LEVEL_EDITOR_MODE) {
                    this.manager.getNavigationView().setVisible(false);
                } else if (!this.manager.getNavigationView().isVisible()) {
                    this.manager.getNavigationView().setVisible(true);
                }
                if (mode == GameState.SETTINGS_STATE) {
                    SoundManager.stop();
                    SoundManager.playSoundEffect(SoundEffect.OPEN_SETTINGS_SOUND_EFFECT);
                    this.manager.getNavigationView().setVisible(false);
                }
            }
        }

        if (action.equals("CHANGE_LEVEL"))

        {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String level = (String) button.getClientProperty("action");
                if (level != null) {
                    String[] parts = level.split("_");// Permet de séparer le mot LEVEL_ et le numéro du niveau
                    if (parts.length == 2) {
                        // int levelId = Integer.parseInt(parts[1]);
                        // this.manager.showScene(GameState.CHALLENGE_MODE, levelId); //TODO: Créer la
                        // méthode nécessaire
                        // this.manager.gameState = GameState.CHALLENGE_MODE;
                    }
                }

            }
        }

        // TODO: Gérer le changement de page correctement
        if (action.equals("UPDATE_PAGE")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("SHOW_NEXT_PAGE")) {
                    this.gameEngine.getChallengeModeView().showNextPage();
                }

                if (buttonAction.equals("SHOW_PREVIOUS_PAGE")) {
                    this.gameEngine.getChallengeModeView().showPreviousPage();
                }

            }
        }
        if (action.equals("LOAD_LEVEL")) {
            SoundManager.stop();
            SoundManager.playSoundEffect(SoundEffect.GAME_START_SOUND_EFFECT);
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                int levelNumber = (int) button.getClientProperty("action");

                this.gameEngine.setCurrentLevelNumber(levelNumber);
                this.gameEngine.setLevel(LevelManager.loadLevel(levelNumber));
                this.gameEngine.getLevel().addObserver(this.gameEngine.getMenuController());
                this.gameEngine.setLevelDisplay(new LevelDisplay(this.gameEngine.getLevel()));
                this.gameEngine.getLevelDisplay().getMenuBar().addObserver(this.gameEngine.getMenuController());

                this.manager.addToMainPanel(this.gameEngine.getLevelDisplay(), GameState.IN_GAME.toString());
                this.manager.showScene(GameState.IN_GAME);
                this.manager.setComponentVisible(this.manager.getNavigationView(), false);
                // TODO: Revoir le getter

                this.manager.prevGameState = this.manager.gameState;
                this.manager.gameState = GameState.IN_GAME;

            }

            SoundManager.playMusic();
        }

        if (action.equals("UPDATE_MOVE")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("UNDO")) {
                    this.gameEngine.getLevel().getUndoRedoModel().undoAction();
                }
                if (buttonAction.equals("REDO")) {
                    this.gameEngine.getLevel().getUndoRedoModel().redoAction();
                }
                this.gameEngine.getLevelDisplay().repaint();
            }
        }
        if (action.equals("TIME_UPDATED")) {
            if (this.gameEngine.getLevelDisplay().getMenuBar() != null) {
                this.gameEngine.getLevelDisplay().getMenuBar().updateTimeLabel();
            }
        }
    }

}