package com;

import javax.swing.*;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.MusicScene;
import com.view.MainMenuView;
import com.view.NavigationView;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SceneManager extends JFrame implements Observable {
    private final List<Observer> observers = new ArrayList<>();

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel southPanel;
    private NavigationView navigationView;

    public GameState gameState;
    public GameState prevGameState;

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
        setResizable(false);

        ImageIcon logo = new ImageIcon("assets/image/quadline.png");
        Image image = logo.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
        setIconImage(image);

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width / 2 - getWidth() / 2, dim.height / 2 - getHeight() / 2);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.add(new MainMenuView(), GameState.TITLE_SCREEN.toString());

        navigationView = new NavigationView();
        southPanel = new JPanel(new BorderLayout()); // Utilisation de BorderLayout pour le southPanel
        southPanel.add(navigationView);
        this.gameState = GameState.TITLE_SCREEN;

        getContentPane().add(mainPanel, BorderLayout.CENTER);
        getContentPane().add(southPanel, BorderLayout.SOUTH);
        showScene(gameState);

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

    public void setComponentVisible(Component component, boolean visible) {
        if (component != null) {
            component.setVisible(visible);
        }
    }

    public NavigationView getNavigationView() {
        return this.navigationView;
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    public GameState getPreviousState() {
        return this.prevGameState;
    }

}