package com.controller;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

import com.GameEngine;
import com.LevelManager;
import com.SceneManager;
import com.core.Level;
import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.LevelDisplay;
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
                    SoundManager.playMusic(SoundManager.GameStateToMusicScene(mode)); // Jouer la musique pour le mode de jeu
                }
                if (!this.gameEngine.getNavigationView().isVisible()
                        && this.manager.gameState != GameState.IN_GAME
                        && this.manager.gameState != GameState.SETTINGS_STATE
                        && this.manager.gameState != GameState.INFORMATION_STATE
                        && this.manager.gameState != GameState.LOADING_SCREEN
                    ) {
                    this.gameEngine.getNavigationView().setVisible(true);
                }

                if (mode == GameState.SETTINGS_STATE) {
                    SoundManager.playSoundEffect(SoundEffect.OPEN_SETTINGS_SOUND_EFFECT);
                    this.gameEngine.getNavigationView().setVisible(false);
                }

                if (mode == GameState.LEVEL_EDITOR_MODE) {
                    this.gameEngine.getNavigationView().setVisible(false);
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
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                int levelNumber = (int) button.getClientProperty("action");

                // Création et affichage de l'écran de chargement
                LoadingScreen loadingScreen = new LoadingScreen();
                loadingScreen.setMessage("Initialisation...");
                this.manager.addToMainPanel(loadingScreen, "LOADING_SCREEN");
                this.manager.showScene(GameState.LOADING_SCREEN);

                // Chargement asynchrone
                new SwingWorker<Void, Integer>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        // Étape 1: Préparation (10%)
                        publish(10);
                        loadingScreen.setMessage("Arrêt des sons...");
                        SoundManager.stop();
                        SoundManager.playSoundEffect(SoundEffect.GAME_START_SOUND_EFFECT);
                        gameEngine.getNavigationView().setVisible(false);

                        // Étape 2: Chargement du niveau (30%)
                        loadingScreen.setMessage("Chargement du niveau " + levelNumber + "...");
                        publish(30);
                        gameEngine.setCurrentLevelNumber(levelNumber);
                        Level level = LevelManager.loadLevel(levelNumber); // Charge le niveau (étape longue)
                        gameEngine.setLevel(level);

                        // Étape 3: Initialisation de l'affichage (20%)
                        loadingScreen.setMessage("Préparation de l'interface...");
                        publish(50);
                        gameEngine.getLevel().addObserver(gameEngine.getMenuController());
                        LevelDisplay levelDisplay = new LevelDisplay(gameEngine);
                        gameEngine.setLevelDisplay(levelDisplay);

                        // Étape 4: Configuration des observateurs (10%)
                        loadingScreen.setMessage("Finalisation...");
                        publish(60);
                        levelDisplay.getMenuBar().addObserver(gameEngine.getMenuController());
                        levelDisplay.addObserver(gameEngine.getMenuController());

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
        }
        if (action.equals("UPDATE_MOVE")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("UNDO")) {
                    this.gameEngine.getLevel().undoAction();
                }
                if (buttonAction.equals("REDO")) {
                    this.gameEngine.getLevel().redoAction();
                }
                this.gameEngine.getLevelDisplay().repaint();
            }
        }
        if (action.equals("TIME_UPDATED")) {
            if (this.gameEngine.getLevelDisplay().getMenuBar() != null) {
                this.gameEngine.getLevelDisplay().getMenuBar().updateTimeLabel();
            }
        }
        if (action.equals("GAME_FINISHED")) {
            if (manager.getGameState() == GameState.IN_GAME) {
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
                });
            }
        }
    }

    // public void reloadCurrentLevel() {
    //     int currentLevelNumber = gameEngine.getCurrentLevelNumber();

    //     gameEngine.setLevel(LevelManager.loadLevel(currentLevelNumber));
    //     gameEngine.setLevelDisplay(new LevelDisplay(gameEngine.getLevel()));

    //     manager.addToMainPanel(gameEngine.getLevelDisplay(), GameState.IN_GAME.toString());
    //     manager.showScene(GameState.IN_GAME);
    //     manager.setComponentVisible(gameEngine.getNavigationView(), false);
    // }
}
