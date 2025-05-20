package com.controller;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

import com.GameEngine;
import com.SceneManager;
import com.core.Level;
import com.model.GameModel;
import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.MusicScene;
import com.view.ChallengeModeView;
import com.view.ui.LoadingScreen;
import com.view.ui.VictoryPopup;

/**
 * <h1>MenuController</h1>
 * <p>
 * The <code>MenuController</code> class manages all interactions within the
 * menu system of the game.
 * It observes changes in the {@link SceneManager} and reacts accordingly by
 * updating the game scene,
 * handling level loading, scene transitions, and user navigation.
 * </p>
 *
 * <h2>Responsibilities:</h2>
 * <ul>
 * <li>Observe changes in the {@link SceneManager} for game mode updates.</li>
 * <li>Change the current scene based on user actions (e.g., selecting a new
 * game mode).</li>
 * <li>Handle asynchronous level loading and display a loading screen.</li>
 * <li>Manage navigation between different game states and views.</li>
 * <li>Display victory popups and handle retry/menu actions.</li>
 * </ul>
 *
 * <h2>Usage:</h2>
 * <p>
 * This class should be instantiated with a reference to a {@link GameEngine}.
 * Once instantiated, it automatically subscribes as an observer to the
 * {@link SceneManager}
 * and can react to scene changes and user actions.
 * </p>
 *
 * <h2>Typical Workflow:</h2>
 * <ol>
 * <li>User interacts with the menu or navigation UI.</li>
 * <li>The controller receives the event via <code>update()</code>.</li>
 * <li>The controller updates the scene, loads levels, or displays popups as
 * needed.</li>
 * <li>Handles transitions between game states and manages loading screens.</li>
 * </ol>
 *
 * @author Ouahid HOUAT
 * @author Marc YOUNAN
 * @version 3.1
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
     * to the provided {@link SceneManager}. This allows the controller to be
     * notified
     * whenever there is a change in the scene or game mode.
     * </p>
     *
     * @param gameEngine The {@link GameEngine} instance that manages game logic and
     *                   scenes.
     */
    public MenuController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.manager = this.gameEngine.getSceneManager();
        this.gameModel = this.gameEngine.getGameModel();
        this.challengeModeView = this.gameEngine.getChallengeModeView();
        this.loadingScreen = new LoadingScreen();
    }

    /**
     * <h3>Update</h3>
     * <p>
     * This method is triggered when an observed {@link Observable} notifies a
     * change.
     * It is responsible for handling scene changes, level loading, navigation, and
     * other menu-related actions.
     * </p>
     *
     * <ul>
     * <li>If the action is "CHANGE_GAMESTATE", the controller changes the game
     * state.</li>
     * <li>If the action is "UPDATE_PAGE", it navigates between challenge mode
     * pages.</li>
     * <li>If the action is "LOAD_LEVEL", it loads a level asynchronously and shows
     * a loading screen.</li>
     * <li>If the action is "GAME_FINISHED", it triggers the win notification.</li>
     * </ul>
     *
     * @param o      The {@link Observable} object notifying the change.
     * @param arg    The argument associated with the event (e.g.,
     *               {@link GameState}, {@link JButton}, or level name).
     * @param action The action that triggered the update (e.g., "CHANGE_GAMESTATE",
     *               "LOAD_LEVEL").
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

                // Show and configure the loading screen
                setupLoadingScreen("Loading level...");
                this.manager.addToMainPanel(loadingScreen, "LOADING_SCREEN");
                this.manager.showScene(GameState.LOADING_SCREEN);
                this.manager.gameState = GameState.LOADING_SCREEN;
                this.gameEngine.getNavigationView().setVisible(false);

                // Load the level asynchronously
                new SwingWorker<Void, Integer>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        // Step 1: Preparation (10%)
                        publish(10);
                        Thread.sleep(200);

                        // Step 2: Load level (50%)
                        publish(50);
                        gameModel.loadLevel(levelNumber);

                        // Step 3: Initialize display (80%)
                        publish(80);
                        Thread.sleep(200);

                        // Step 4: Finalization (100%)
                        publish(100);
                        Thread.sleep(100);

                        return null;
                    }

                    @Override
                    protected void process(List<Integer> chunks) {
                        // Update progress bar
                        int progress = chunks.get(chunks.size() - 1);
                        loadingScreen.setProgress(progress);
                    }

                    @Override
                    protected void done() {
                        try {
                            get();
                            manager.removeFromMainPanel(loadingScreen);
                            manager.showScene(GameState.IN_GAME);
                            manager.gameState = GameState.IN_GAME;
                        } catch (Exception e) {
                            e.printStackTrace();
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Erreur lors du chargement du niveau : " + e.getMessage(),
                                    "Erreur",
                                    JOptionPane.ERROR_MESSAGE);
                            manager.removeFromMainPanel(loadingScreen);
                            manager.showScene(GameState.TITLE_SCREEN);
                            manager.gameState = GameState.TITLE_SCREEN;
                            SoundManager.playMusic(MusicScene.TITLE_SCREEN);
                            if (!gameEngine.getNavigationView().isVisible()) {
                                gameEngine.getNavigationView().setVisible(true);
                            }
                        }
                    }
                }.execute();
            }

            if (arg instanceof String) {
                String name = (String) arg;
                this.gameModel.loadLevelEditor(name);
            }
        }

        if (action.equals("GAME_FINISHED")) {
            if (manager.getGameState() == GameState.IN_GAME) {
                this.gameModel.notifyWin();
            }
        }

        // Uncomment and adapt if undo/redo or time update features are reactivated
        // if (action.equals("UPDATE_MOVE")) { ... }
        // if (action.equals("TIME_UPDATED")) { ... }
    }

    /**
     * Returns the list of observers registered to this controller.
     *
     * @return The list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }

    /**
     * Displays the victory popup and handles retry/menu actions.
     * On retry, resets the current level. On menu, returns to the title screen and
     * plays the title music.
     */
    public void showVictoryPopup() {
        SwingUtilities.invokeLater(() -> {
            VictoryPopup popup = new VictoryPopup(manager);

            popup.setRetryAction(e -> {
                this.gameModel.resetLevel();
                popup.dispose();
            });

            popup.setMenuAction(e -> {
                this.manager.showScene(GameState.TITLE_SCREEN);
                this.manager.gameState = GameState.TITLE_SCREEN;
                SoundManager.playMusic(MusicScene.TITLE_SCREEN);
                if (!gameEngine.getNavigationView().isVisible()) {
                    this.gameEngine.getNavigationView().setVisible(true);
                }
                popup.dispose();
            });
            popup.setVisible(true);
        });
    }

    /**
     * Shows the in-game view after loading a level.
     *
     * @param arg The loaded {@link Level} (not used directly here).
     */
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

    /**
     * Shows the in-game view, removes the loading screen, and hides the navigation
     * view.
     */
    public void showInGame() {
        SwingUtilities.invokeLater(() -> {
            this.manager.showScene(GameState.IN_GAME);
            this.manager.removeFromMainPanel(loadingScreen);
            this.manager.gameState = GameState.IN_GAME;
            this.gameEngine.getNavigationView().setVisible(false);
        });
    }

    /**
     * Configures the loading screen with a message and resets its progress.
     *
     * @param message The message to display on the loading screen.
     */
    private void setupLoadingScreen(String message) {
        loadingScreen.setMessage(message);
        loadingScreen.setProgress(0);
    }
}