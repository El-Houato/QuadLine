package com;

import javax.swing.SwingUtilities;

import com.util.*;
import com.util.theme.*;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.core.Level;
import com.model.*;
import com.view.*;
import com.controller.*;

public class GameEngine implements Observer {
    public enum GameState {
        HOME_PAGE,
        TITLE_SCREEN,
        STORY_MODE,
        CHALLENGE_MODE,
        SURVIVAL_MODE,
        MULTIPLAYER_MODE,
        IN_GAME,
        CHAPTER_1,
        CHAPTER_2,
        CHAPTER_3,
        CHAPTER_4,
        CHAPTER_5,
        LOADING_SCREEN,
        SETTINGS_STATE,
        INFORMATION_STATE,
        LEVEL_EDITOR_MODE;
    }

    private ChapterManager chapterManager;
    private SceneManager sceneManager;

    private GameModel model;
    private LevelEditorModel levelEditorModel;

    // private InGameMenuBarView menuBarView;
    
    private HomeView homeView;
    private StoryModeView storyModeView;
    private ChallengeModeView challengeModeView;
    private SurvivalModeView survivalModeView;
    private NavigationView navigationView;
    private SettingsView settingsView;
    private LevelEditorView levelEditorView;
    private InformationView informationView;
    private GameView gameView;

    private MenuController menuController;
    private ChapterController chapterController;
    private GameController gameController;
    private LevelEditorController levelEditorController;

    private ThemeManager themeManager;
    private int currentLevelNumber;

    public GameEngine() {

        // * UTIL
        this.sceneManager = new SceneManager();
        this.chapterManager = new ChapterManager();
        // * MODEL
        this.model = new GameModel();
        this.levelEditorModel = new LevelEditorModel();

        // * THEME
        this.themeManager = new ThemeManager();

        // * VIEW
        instanciateAllViews();

        // * CONTROLLER
        this.menuController = new MenuController(this);
        this.chapterController = new ChapterController(this);
        this.gameController = new GameController(this.model, this.gameView, this.menuController);
        this.levelEditorController = new LevelEditorController(this.levelEditorModel, this.levelEditorView, this);

        // * CORE
        // this.level = null;

        // * OBSERVERS
        addAllObservers();
    }

    public void start() {
        // ? A quoi cela sert-t-il?
        SwingUtilities.invokeLater(() -> {
            addAllPanels();
        });
    }

    private void instanciateAllViews() {
        this.storyModeView = new StoryModeView(this.chapterManager.getCurrentChapterIndex());
        this.challengeModeView = new ChallengeModeView();
        this.survivalModeView = new SurvivalModeView();
        this.settingsView = new SettingsView(this.sceneManager, this.themeManager);
        this.homeView = this.sceneManager.getHomeView();
        this.informationView = new InformationView();
        this.levelEditorView = new LevelEditorView(this.levelEditorModel);
        this.navigationView = new NavigationView();
        
        this.navigationView.setVisible(false);
        this.gameView = new GameView();
    }

    private void addAllPanels() {
        this.sceneManager.addToMainPanel(this.storyModeView, GameState.STORY_MODE.toString());
        this.sceneManager.addToMainPanel(this.challengeModeView, GameState.CHALLENGE_MODE.toString());
        this.sceneManager.addToMainPanel(this.survivalModeView, GameState.SURVIVAL_MODE.toString());
        this.sceneManager.addToSouthPanel(this.navigationView);
        this.sceneManager.addToMainPanel(this.settingsView, GameState.SETTINGS_STATE.toString());
        this.sceneManager.addToMainPanel(this.levelEditorView, GameState.LEVEL_EDITOR_MODE.toString());
        this.sceneManager.addToMainPanel(this.informationView, GameState.INFORMATION_STATE.toString());
        this.sceneManager.addToMainPanel(this.gameView, GameState.IN_GAME.toString());

        this.sceneManager.revalidate();
        this.sceneManager.repaint();
    }

    private void addAllObservers() {

        // * MODEL
        this.model.addObserver(this.gameController);

        // * VIEW
        this.sceneManager.addObserver(this.menuController);
        this.sceneManager.addObserver(this.chapterController);
        this.sceneManager.addObserver(this.gameController);

        this.homeView.addObserver(this.menuController);
        this.storyModeView.addObserver(this.menuController);
        this.storyModeView.getChapterView().addObserver(this.chapterController);
        this.storyModeView.getChapterView().addObserver(this.menuController);
        this.challengeModeView.addObserver(this.menuController);
        this.survivalModeView.addObserver(this.menuController);
        this.settingsView.addObserver(this.menuController);
        this.informationView.addObserver(this.menuController);
        this.navigationView.addObserver(this.menuController);
        this.levelEditorView.addObserver(this.menuController);

        this.themeManager.addObserver(this.challengeModeView);
        this.themeManager.addObserver(this.navigationView);
        this.themeManager.addObserver(this.homeView);

        this.menuController.addObserver(this);
        this.chapterController.addObserver(this);
        this.gameController.addObserver(this);
    }

    public void changeGameState(GameState arg) {
        if (this.sceneManager.gameState != arg) {
            if (this.sceneManager.gameState == GameState.SETTINGS_STATE) {
                SoundManager.playSoundEffect(SoundEffect.CLOSE_SETTINGS_SOUND_EFFECT);
                SoundManager.resume();
            }
            this.sceneManager.showScene(arg);
            this.sceneManager.prevGameState = this.sceneManager.gameState;
            this.sceneManager.gameState = arg;
            SoundManager.playSoundEffect(SoundEffect.CLICK_SOUND_EFFECT);
            SoundManager.playMusic(SoundManager.GameStateToMusicScene(arg)); // Jouer la musique pour le mode
                                                                             // de jeu
        }
        if (!this.navigationView.isVisible() && this.sceneManager.gameState != GameState.IN_GAME
                && this.sceneManager.gameState != GameState.SETTINGS_STATE
                && this.sceneManager.gameState != GameState.INFORMATION_STATE
                && this.sceneManager.gameState != GameState.LOADING_SCREEN) {
            this.navigationView.setVisible(true);
        }
        if (arg == GameState.SETTINGS_STATE) {
            SoundManager.playSoundEffect(SoundEffect.OPEN_SETTINGS_SOUND_EFFECT);
            this.navigationView.setVisible(false);
        }
    }

    public ChapterManager getChapterManager() {
        return chapterManager;
    }

    public SceneManager getSceneManager() {
        return sceneManager;
    }

    public StoryModeView getStoryModeView() {
        return storyModeView;
    }

    public ChallengeModeView getChallengeModeView() {
        return challengeModeView;
    }

    public SurvivalModeView getSurvivalModeView() {
        return survivalModeView;
    }

    public MenuController getMenuController() {
        return menuController;
    }

    public void setCurrentLevelNumber(int levelNumber) {
        this.currentLevelNumber = levelNumber;
    }

    public int getCurrentLevelNumber() {
        return currentLevelNumber;
    }

    public NavigationView getNavigationView() {
        return this.navigationView;
    }

    public GameModel getGameModel() {
        return this.model;
    }

    @Override
    public void update(Observable o, Object arg, String action) {

    }
}
