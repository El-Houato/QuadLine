package com.model;

import javax.swing.*;
import com.util.Observable;
import com.util.sound.SoundManager;
import com.view.ChallengeModeView;
import com.view.MainMenuView;
import com.view.MultiplayerModeView;
import com.view.StoryModeView;
import com.view.SurvivalModeView;
import java.awt.*;

/**
 * <p>
 * Controller for managing scenes in the game.
 * </p>
 * This class handles the display of different game modes and manages scene
 * transitions
 * using a {@link CardLayout}. It is responsible for showing the correct view
 * for each
 * mode and ensuring the appropriate music is played.
 * 
 * @author Marc Younan
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class SceneManager extends JFrame implements Observable {

    /**
     * Enum representing the available game modes.
     * Each mode corresponds to a different scene in the game.
     */
    public enum GameMode {
        MAIN_SCREEN, // Main Menu
        STORY_MODE, // Story Mode
        CHALLENGE_MODE, // Challenge Mode
        SURVIVAL_MODE, // Survival Mode
        MULTIPLAYER_MODE; // Multiplayer Mode
    }

    private CardLayout cardLayout; // Layout manager for switching between scenes
    private JPanel mainPanel; // Main panel holding all the scenes

    private MainMenuView mainMenuView; // View for the main menu
    private StoryModeView storyModeView; // View for the story mode
    private ChallengeModeView challengeModeView; // View for the challenge mode
    private SurvivalModeView survivalModeView; // View for the survival mode
    private MultiplayerModeView multiplayerModeView; // View for the multiplayer mode

    private int currentChapter = 0; // Current chapter in the story mode

    /**
     * Constructor that sets up the window and initializes views for each game mode.
     * It also sets the layout and the initial scene to be shown.
     */
    public SceneManager() {
        super("Quadline");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set window size
        int width = (int) (1920 * 0.6);
        int height = (int) (1080 * 0.6);
        setSize(width, height);

        // Set minimum window size
        int minWidth = (int) (1920 * 0.4);
        int minHeight = (int) (1080 * 0.4);
        setMinimumSize(new Dimension(minWidth, minHeight));

        // Set window icon
        ImageIcon logo = new ImageIcon("assets/image/quadline.jpg");
        setIconImage(logo.getImage());

        // Center the window on the screen
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width / 2 - getWidth() / 2, dim.height / 2 - getHeight() / 2);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Initialize the views
        this.mainMenuView = new MainMenuView(this);
        this.storyModeView = new StoryModeView(this);
        this.challengeModeView = new ChallengeModeView(this);
        this.survivalModeView = new SurvivalModeView(this);
        this.multiplayerModeView = new MultiplayerModeView(this);

        // Add views to the panel
        mainPanel.add(mainMenuView, "MainMenu");
        mainPanel.add(storyModeView, "StoryMode");
        mainPanel.add(challengeModeView, "ChallengeMode");
        mainPanel.add(survivalModeView, "SurvivalMode");
        mainPanel.add(multiplayerModeView, "MultiplayerMode");

        getContentPane().add(mainPanel);
        showScene(GameMode.MAIN_SCREEN);

        setVisible(true);
    }

    /**
     * Show the scene corresponding to the selected game mode.
     * The scene's name is used to switch between panels, and the appropriate music
     * is played.
     *
     * @param mode The game mode to be shown (e.g., Main Menu, Story Mode).
     */
    public void showScene(GameMode mode) {

        // Switch the panel based on the game mode
        cardLayout.show(mainPanel, getSceneName(mode));
        mainPanel.revalidate();
        mainPanel.repaint();

        // Play the corresponding music for the selected mode
        SoundManager.playMusicForScene(mode, true);
    }

    /**
     * Get the scene name based on the selected game mode.
     * This is used to switch between different panels in the {@link CardLayout}.
     *
     * @param mode The game mode to retrieve the scene name for.
     * @return The name of the scene (panel) corresponding to the selected game
     *         mode.
     */
    private String getSceneName(GameMode mode) {
        switch (mode) {
            case MAIN_SCREEN:
                return "MainMenu";
            case STORY_MODE:
                return "StoryMode";
            case CHALLENGE_MODE:
                return "ChallengeMode";
            case SURVIVAL_MODE:
                return "SurvivalMode";
            case MULTIPLAYER_MODE:
                return "MultiplayerMode";
            default:
                throw new IllegalArgumentException("Unknown mode: " + mode);
        }
    }

    public void nextChapter() {
        currentChapter++;
        notifyObservers(this,currentChapter, "UPDATE_CHAPTER");
    }

    public void previousChapter() {
        currentChapter--;
        notifyObservers(this,currentChapter, "UPDATE_CHAPTER");
    }

    public int getCurrentChapter() {
        return currentChapter;
    }
}
