package com;

import javax.swing.*;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.json.JSONFileManager;
import com.util.sound.SoundManager;
import com.view.HomeView;
import com.util.sound.SoundManager.MusicScene;
import com.view.MainMenuView;
import com.view.ui.LoadingScreen;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>SceneManager</h1>
 * <p>
 * The <b>SceneManager</b> class is responsible for managing the main
 * application window,
 * handling scene transitions, and maintaining references to the main panels and
 * views.
 * It uses a {@link CardLayout} to switch between different game states (scenes)
 * and
 * provides utility methods for adding/removing components and controlling
 * visibility.
 * </p>
 *
 * <h2>Features:</h2>
 * <ul>
 * <li>Manages the main application window and its layout.</li>
 * <li>Handles scene transitions using a {@link CardLayout}.</li>
 * <li>Provides methods to add or remove components from the main panel or south
 * panel.</li>
 * <li>Maintains references to the current and previous game states.</li>
 * <li>Supports the observer pattern for MVC architecture.</li>
 * <li>Loads window size and settings from a JSON configuration file.</li>
 * </ul>
 *
 * <h2>Usage:</h2>
 * <p>
 * Instantiate <code>SceneManager</code> as the main application frame.
 * Use {@link #showScene(GameState)} to switch between scenes.
 * Use {@link #addToMainPanel(Component, String)} and
 * {@link #removeFromMainPanel(LoadingScreen)}
 * to manage dynamic content.
 * </p>
 *
 * @author Ouahid HOUAT
 * @author Marc YOUNAN
 * @version 2.0
 */
public class SceneManager extends JFrame implements Observable {
    private final List<Observer> observers = new ArrayList<>();

    private JPanel mainPanel;
    private CardLayout cardLayout;
    private HomeView homeView;

    public GameState gameState;
    public GameState prevGameState;

    /**
     * Constructs the SceneManager, initializes the main window, loads settings,
     * and sets up the initial scenes and layout.
     */
    public SceneManager() {
        super("Quadline");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        int width = readWidth();
        int height = readHeight();
        setSize(width, height);

        int minWidth = (int) (1920 * 0.4);
        int minHeight = (int) (1080 * 0.4);
        setMinimumSize(new Dimension(minWidth, minHeight));
        setResizable(false);

        ImageIcon logo = new ImageIcon("assets/image/quadline.png");
        Image image = logo.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
        setIconImage(image);

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width / 2 - getWidth() / 2, dim.height / 2 - getHeight() / 2);

        this.cardLayout = new CardLayout();
        this.mainPanel = new JPanel(cardLayout);
        this.homeView = new HomeView();
        this.mainPanel.add(homeView, GameState.HOME_PAGE.toString());
        this.gameState = GameState.HOME_PAGE;

        this.mainPanel.add(new MainMenuView(), GameState.TITLE_SCREEN.toString());

        getContentPane().add(this.mainPanel, BorderLayout.CENTER);
        showScene(this.gameState);

        setVisible(true);
        setLocationRelativeTo(null);
        SoundManager.playMusic(MusicScene.TITLE_SCREEN);
    }

    /**
     * Switches the displayed scene to the given game state.
     *
     * @param mode The {@link GameState} to display.
     */
    public void showScene(GameState mode) {
        cardLayout.show(mainPanel, mode.toString());
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    /**
     * Adds a component to the main panel with the specified layout constraints.
     *
     * @param comp        The component to add.
     * @param constraints The layout constraints (usually the scene name).
     */
    public void addToMainPanel(Component comp, String constraints) {
        this.mainPanel.add(comp, constraints);
    }

    /**
     * Adds a component to the south panel of the window.
     *
     * @param comp The component to add.
     */
    public void addToSouthPanel(Component comp) {
        getContentPane().add(comp, BorderLayout.SOUTH);
    }

    /**
     * Sets the visibility of a given component.
     *
     * @param component The component to show or hide.
     * @param visible   True to show, false to hide.
     */
    public void setComponentVisible(Component component, boolean visible) {
        if (component != null) {
            component.setVisible(visible);
        }
    }

    /**
     * Returns the list of observers registered to this SceneManager.
     *
     * @return The list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    /**
     * Returns the HomeView instance.
     *
     * @return The {@link HomeView}.
     */
    public HomeView getHomeView() {
        return this.homeView;
    }

    /**
     * Returns the previous game state.
     *
     * @return The previous {@link GameState}.
     */
    public GameState getPreviousState() {
        return this.prevGameState;
    }

    /**
     * Returns the current game state.
     *
     * @return The current {@link GameState}.
     */
    public GameState getGameState() {
        return this.gameState;
    }

    /**
     * Reads the window height from the settings JSON file.
     *
     * @return The window height.
     */
    private static int readHeight() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        int height = (int) reader.read("settings.dimension.height");
        return height;
    }

    /**
     * Reads the window width from the settings JSON file.
     *
     * @return The window width.
     */
    private static int readWidth() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        int width = (int) reader.read("settings.dimension.width");
        return width;
    }

    /**
     * Removes the given loading screen from the main panel.
     *
     * @param loadingScreen The {@link LoadingScreen} to remove.
     */
    public void removeFromMainPanel(LoadingScreen loadingScreen) {
        if (loadingScreen != null) {
            this.mainPanel.remove(loadingScreen);
            this.mainPanel.revalidate();
            this.mainPanel.repaint();
        }
    }
}