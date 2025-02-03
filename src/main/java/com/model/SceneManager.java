package com.model ;

import javax.swing.*;
import com.view.GameScene;
import com.view.MainMenu;
import java.awt.*;

public class SceneManager extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public SceneManager() {
        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initial screen size
        int width = (int) (1920 * 0.75);  
        int height = (int) (1080 * 0.75); 
        setSize(width, height);

        // Minimal screen size
        int minWidth = (int) (1920 * 0.4);  
        int minHeight = (int) (1080 * 0.4); 
        setMinimumSize(new Dimension(minWidth, minHeight));

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Ajout des scènes
        mainPanel.add(new MainMenu(this), "MainMenu");
        mainPanel.add(new GameScene(this), "GameScene");

        getContentPane().add(mainPanel);
        showScene("MainMenu"); 

        setVisible(true);
    }

    public void showScene(String sceneName) {
        cardLayout.show(mainPanel, sceneName);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SceneManager::new);
    }
}
