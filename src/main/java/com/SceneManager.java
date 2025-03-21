package com;

import javax.swing.*;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.sound.SoundManager;
import java.awt.*;

public class SceneManager extends JFrame implements Observable {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel southPanel;

    public GameState gameState;

    public SceneManager() {
        super("Quadline");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        int width = (int) (1920 * 0.6);
        int height = (int) (1080 * 0.6);
        setSize(width, height);

        int minWidth = (int) (1920 * 0.4);
        int minHeight = (int) (1080 * 0.4);
        setMinimumSize(new Dimension(minWidth, minHeight));

        ImageIcon logo = new ImageIcon("assets/image/quadline.png");
        Image image = logo.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
        setIconImage(image);

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width / 2 - getWidth() / 2, dim.height / 2 - getHeight() / 2);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        southPanel = new JPanel(new BorderLayout()); // Utilisation de BorderLayout pour le southPanel

        this.gameState = GameState.TITLE_SCREEN;

        getContentPane().add(mainPanel, BorderLayout.CENTER);
        getContentPane().add(southPanel, BorderLayout.SOUTH);
        showScene(gameState);

        setVisible(true);
    }

    public void showScene(GameState mode) {
        cardLayout.show(mainPanel, getSceneName(mode));
        mainPanel.revalidate();
        mainPanel.repaint();
        SoundManager.playMusic(mode); // Jouer la musique pour le mode de jeu
    }

    private String getSceneName(GameState mode) {
        switch (mode) {
            case TITLE_SCREEN:
                return "MainMenu";
            case STORY_MODE:
                return "StoryMode";
            case CHALLENGE_MODE:
                return "ChallengeMode";
            case SURVIVAL_MODE:
                return "SurvivalMode";
            case MULTIPLAYER_MODE:
                return "MultiplayerMode";
            case IN_GAME:
                return "Ingame";
            default:
                throw new IllegalArgumentException("Unknown mode: " + mode);
        }
    }

    public void addToMainPanel(Component comp, String constraints) {
        this.mainPanel.add(comp, constraints);
    }

    public void addToSouthPanel(Component comp) {
        this.southPanel.add(comp); // Ajout de navigationView au centre de southPanel

    }

    public void setComponentVisible(Component component, boolean visible) {
        if (component != null) {
            component.setVisible(visible);
        }
    }

    // ! Refonte de la logique des changements de chapitre nécessaire !!!
    // public void nextChapter() {
    // if (this.chapterManager.nextChapter()) {
    // notifyObservers(this, this.chapterManager.getCurrentChapter().getId(),
    // "UPDATE_CHAPTER");
    // }
    // }

    // public void previousChapter() {
    // if (this.chapterManager.previousChapter()) {
    // notifyObservers(this, this.chapterManager.getCurrentChapter().getId(),
    // "UPDATE_CHAPTER");
    // }
    // }

    // public int getCurrentChapter() {
    // return chapterManager.getCurrentChapter().getId();
    // }

    // public ChapterView getChapterView() {
    // return this.storyModeView.getChapterView();
    // }

    // public ChapterManager getChapterManager() {
    // return this.chapterManager;
    // }

    // public ChallengeModeView getChallengeModeView() {
    // return this.challengeModeView;
    // }

    // public MainMenuView getMainMenuView() {
    // return mainMenuView;
    // }

    // public StoryModeView getStoryModeView() {
    // return storyModeView;
    // }

    // public SurvivalModeView getSurvivalModeView() {
    // return survivalModeView;
    // }

    // public MultiplayerModeView getMultiplayerModeView() {
    // return multiplayerModeView;
    // }

    // public NavigationView getNavigationView() {
    // return navigationView;
    // }

}