package com.controller;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.SwingUtilities;

import com.GameEngine;
import com.SceneManager;
import com.core.Level;
import com.model.GameModel;
import com.GameEngine.GameState;
import com.LevelManager;
import com.util.Observable;
import com.util.Observer;
import com.view.ChallengeModeView;
import com.view.ui.LoadingScreen;
import com.view.ui.VictoryPopup;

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
 * @version 3.0
 */
public class MenuController implements Observer, Observable {

    private GameEngine gameEngine;
    private SceneManager manager;
    private GameModel gameModel;

    LoadingScreen loadingScreen;

    private ChallengeModeView challengeModeView;

    private final List<Observer> observers = new ArrayList<>();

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
        this.gameModel = this.gameEngine.getGameModel();

        this.challengeModeView = this.gameEngine.getChallengeModeView();

        loadingScreen = new LoadingScreen();
        this.manager.addToMainPanel(loadingScreen, "LOADING_SCREEN");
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

        if (action.equals("CHANGE_GAMESTATE")) {
            if (arg instanceof GameState) {
                GameState mode = (GameState) arg;
                this.gameEngine.changeGameState(mode);
            }
        }

        if (action.equals("UPDATE_PAGE")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("SHOW_NEXT_PAGE")) {
                    this.challengeModeView.showNextPage();
                }
                if (buttonAction.equals("SHOW_PREVIOUS_PAGE")) {
                    this.challengeModeView.showPreviousPage();
                }
            }
        }

        if (action.equals("LOAD_LEVEL")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                int levelNumber = (int) button.getClientProperty("action");
                this.gameModel.loadLevel(levelNumber);
            }
        }

        if (action.equals("GAME_FINISHED")) {
            if (manager.getGameState() == GameState.IN_GAME) {
                this.gameModel.notifyWin();
            }
        }

        // ! REVOIR
        // TODO: Refaire fonctionner les boutons undo Redo
        // if (action.equals("UPDATE_MOVE")) {
        // if (arg instanceof JButton) {
        // JButton button = (JButton) arg;
        // String buttonAction = (String) button.getClientProperty("action");
        // if (buttonAction.equals("UNDO")) {
        // this.gameEngine.getLevel().undoAction();
        // }
        // if (buttonAction.equals("REDO")) {
        // this.gameEngine.getLevel().redoAction();
        // }
        // this.gameEngine.getLevelDisplay().repaint();
        // }
        // }
        // ! REVOIR
        // TODO: Refaire fonctionner l'affichage du temps
        // if (action.equals("TIME_UPDATED")) {
        // if (this.gameEngine.getLevelDisplay().getMenuBar() != null) {
        // this.gameEngine.getLevelDisplay().getMenuBar().updateTimeLabel();
        // }
        // }
    }

    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }

    public void showVictoryPopup() {
        SwingUtilities.invokeLater(() -> {
            VictoryPopup popup = new VictoryPopup(manager);

            popup.setRetryAction(e -> {
                LevelManager.reloadCurrentLevel();

                // this.gameView.getLevelDisplay().repaint(); //! Il faut repaint le niveau
                popup.dispose();
            });
            popup.setMenuAction(e -> {
                this.manager.showScene(GameState.TITLE_SCREEN);
                this.manager.gameState = GameState.TITLE_SCREEN;
                if (!gameEngine.getNavigationView().isVisible()) {
                    this.gameEngine.getNavigationView().setVisible(true);
                }
                popup.dispose();
            });
            popup.setVisible(true);
        });
    }

    public void showLevel(Level arg) {
        SwingUtilities.invokeLater(() -> {

            this.manager.removeFromMainPanel(loadingScreen);
            this.manager.showScene(GameState.IN_GAME);
            this.manager.gameState = GameState.IN_GAME;
            if (this.gameEngine.getNavigationView().isVisible()) {
                this.gameEngine.getNavigationView().setVisible(false);
            }
        });
    }

    public void showScene(GameState arg) {
        SwingUtilities.invokeLater(() -> {
            this.manager.showScene(arg);
            this.manager.gameState = arg;
            if (arg == GameState.TITLE_SCREEN) {
                this.gameEngine.getNavigationView().setVisible(true);
            }
        });
    }
}