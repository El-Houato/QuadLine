package com.model ;

import javax.swing.*;

import com.view.ChallengeModeView;
import com.view.FreeModeView;
import com.view.MainMenuView;
import com.view.StoryModeView;

import java.awt.*;

public class SceneManager extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public SceneManager() {
        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initial screen size
        int width = (int) (1920 * 0.6);  
        int height = (int) (1080 * 0.6); 
        setSize(width, height);

        // Minimal screen size
        int minWidth = (int) (1920 * 0.4);  
        int minHeight = (int) (1080 * 0.4); 
        setMinimumSize(new Dimension(minWidth, minHeight));

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width/2 - getWidth()/2, dim.height/2 - getHeight()/2) ;

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Added Scenes
        mainPanel.add(new MainMenuView(this), "MainMenu");
        mainPanel.add(new StoryModeView(this), "StoryMode");
        mainPanel.add(new ChallengeModeView(this), "ChallengeMode");
        mainPanel.add(new FreeModeView(this), "FreeMode");

        getContentPane().add(mainPanel);
        showScene("MainMenu"); 

        setVisible(true);
    }

    public void showScene(String sceneName) {
        cardLayout.show(mainPanel, sceneName);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}
