package com.view;

import javax.swing.*;

import com.model.SceneManager;
import com.util.Observable;
import java.awt.*;

public class MainMenuView extends JPanel implements Observable {

    public MainMenuView(SceneManager manager) {
        setLayout(new BorderLayout());

        // Titre du jeu
        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        // Panneau central ajouter du contenu pour décorer le jeu
        JPanel centerPanel = new JPanel(new GridBagLayout());
        

        add(title, BorderLayout.NORTH);
    }

}
