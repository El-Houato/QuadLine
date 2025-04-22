package com;

import javax.swing.SwingUtilities;

import com.controller.ChapterController;
import com.controller.GameController;
import com.controller.MenuController;
import com.core.Level;
import com.model.GameModel;
import com.util.theme.DefaultTheme;
import com.util.theme.ThemeManager;
import com.view.ChallengeModeView;
import com.view.HomeView;
import com.view.InGameMenuBarView;
import com.view.InformationView;
import com.view.LevelDisplay;
import com.view.SettingsView;
import com.view.NavigationView;
import com.view.StoryModeView;
import com.view.SurvivalModeView;

public class GameEngine {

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
        INFORMATION_STATE;

    }

    private boolean isGameRunning = true;
    private final float fps = 60f;

    private ChapterManager chapterManager;
    private SceneManager sceneManager;

    private GameModel model;

    private HomeView homeView;
    private StoryModeView storyModeView;
    private ChallengeModeView challengeModeView;
    private SurvivalModeView survivalModeView;
    private NavigationView navigationView;

    private LevelDisplay levelDisplay;
    private InGameMenuBarView menuBarView;
    private SettingsView settingsView;
    private InformationView informationView;

    private MenuController menuController;
    private ChapterController chapterController;
    private GameController gameController;

    private ThemeManager themeManager;

    private Level level;
    private int currentLevelNumber;

    public GameEngine() {

        // * UTIL
        this.sceneManager = new SceneManager();
        this.chapterManager = new ChapterManager(); // Initialiser chapterManager avant storyModeView
        // * MODEL
        this.model = new GameModel();

        // * THEME
        this.themeManager = new ThemeManager(new DefaultTheme());

        // * VIEW
        instanciateAllViews();

        // * CONTROLLER
        this.menuController = new MenuController(this);
        this.chapterController = new ChapterController(this);
        this.gameController = new GameController(this.model, this);

        // * CORE
        this.level = null;

        // * OBSERVERS
        addAllObservers();
    }

    public void start() {
        // ? A quoi cela sert-t-il?
        SwingUtilities.invokeLater(() -> {
            addAllPanels();
            this.gameController.setState("Running");
        });

        this.gameLoop();
    }

    public void gameLoop() {
        long lastTime = System.nanoTime();
        final double nsPerUpdate = 1_000_000_000.0 / this.fps;
        double delta = 0.0;

        while (this.isGameRunning) {
            long now = System.nanoTime();
            delta += (now - lastTime) / nsPerUpdate;
            lastTime = now;

            while (delta >= 1) {
                this.gameController.updateGame(1f / this.fps);
                delta -= 1;
            }

            try {
                // Avoid a 100% CPU using rate
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void instanciateAllViews() {
        this.storyModeView = new StoryModeView(this.chapterManager.getCurrentChapterIndex());
        this.challengeModeView = new ChallengeModeView();
        this.survivalModeView = new SurvivalModeView();
        this.settingsView = new SettingsView(this.sceneManager, this.themeManager);
        this.homeView = this.sceneManager.getHomeView();
        this.informationView = new InformationView();
        this.levelDisplay = null;
        this.menuBarView = null;
        this.navigationView = new NavigationView();
        this.navigationView.setVisible(false);
    }

    private void addAllPanels() {
        this.sceneManager.addToMainPanel(this.storyModeView, GameState.STORY_MODE.toString());
        this.sceneManager.addToMainPanel(this.challengeModeView, GameState.CHALLENGE_MODE.toString());
        this.sceneManager.addToMainPanel(this.survivalModeView, GameState.SURVIVAL_MODE.toString());
        this.sceneManager.addToSouthPanel(this.navigationView);
        this.sceneManager.addToMainPanel(this.settingsView, GameState.SETTINGS_STATE.toString());
        this.sceneManager.addToMainPanel(this.informationView, GameState.INFORMATION_STATE.toString());
        // Forcer la mise à jour des composants
        this.sceneManager.revalidate();
        this.sceneManager.repaint();
    }

    private void addAllObservers() {
        this.sceneManager.addObserver(this.menuController);
        this.sceneManager.addObserver(this.chapterController);
        this.sceneManager.addObserver(this.gameController);

        this.homeView.addObserver(this.menuController);
        this.storyModeView.addObserver(this.menuController);
        this.challengeModeView.addObserver(this.menuController);
        this.survivalModeView.addObserver(this.menuController);
        this.settingsView.addObserver(this.menuController);
        this.informationView.addObserver(this.menuController);

        this.navigationView.addObserver(this.menuController);

        this.storyModeView.getChapterView().addObserver(this.chapterController);
        this.storyModeView.getChapterView().addObserver(this.menuController);

        this.themeManager.addObserver(challengeModeView);
        this.themeManager.addObserver(navigationView);
        this.themeManager.addObserver(homeView);
        // this.menuBarView.addObserver(this.menuController);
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

    public LevelDisplay getLevelDisplay() {
        return levelDisplay;
    }

    public void setLevelDisplay(LevelDisplay levelDisplay) {
        this.levelDisplay = levelDisplay;
    }

    public MenuController getMenuController() {
        return menuController;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
        this.level.addObserver(this.gameController);
        this.level.addObserver(this.menuController);
    }

    public void setCurrentLevelNumber(int levelNumber) {
        this.currentLevelNumber = levelNumber;
    }

    public int getCurrentLevelNumber() {
        return currentLevelNumber;
    }

    public InGameMenuBarView getMenuBarView() {
        return menuBarView;
    }

    public NavigationView getNavigationView() {
        return this.navigationView;
    }

    public void setMenuBarView(InGameMenuBarView menuBarView) {
        this.menuBarView = menuBarView;
    }
}