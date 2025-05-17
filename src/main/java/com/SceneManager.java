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

public class SceneManager extends JFrame implements Observable {
    private final List<Observer> observers = new ArrayList<>();

    private JPanel mainPanel;
    private CardLayout cardLayout;
    private HomeView homeView;

    public GameState gameState;
    public GameState prevGameState;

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

    public void showScene(GameState mode) {
        cardLayout.show(mainPanel, mode.toString());
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void addToMainPanel(Component comp, String constraints) {
        this.mainPanel.add(comp, constraints);
    }

    public void addToSouthPanel(Component comp) {
        getContentPane().add(comp, BorderLayout.SOUTH);
    }

    public void setComponentVisible(Component component, boolean visible) {
        if (component != null) {
            component.setVisible(visible);
        }
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    public HomeView getHomeView() {
        return this.homeView;
    }

    public GameState getPreviousState() {
        return this.prevGameState;
    }

    public GameState getGameState() {
        return this.gameState;
    }

    private static int readHeight() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        int height = (int) reader.read("settings.dimension.height");
        return height;
    }

    private static int readWidth() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        int width = (int) reader.read("settings.dimension.width");
        return width;
    }

    public void removeFromMainPanel(LoadingScreen loadingScreen) {
        if (loadingScreen != null) {
            this.mainPanel.remove(loadingScreen);
            this.mainPanel.revalidate();
            this.mainPanel.repaint();
        }
    }
}