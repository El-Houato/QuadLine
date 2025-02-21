package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.view.components.CustomButton;
import java.awt.*;

/**
 * La classe MultiplayerModeView est une vue qui affiche le mode multijoueur
 */
// TODO: Update la vue plus tard lorsque le jeu aura une vraie implémentation du
// mode multijoueur
public class MultiplayerModeView extends JPanel implements Observable {

    /**
     * Constructeur de la classe MultiplayerModeView
     * 
     * @param manager Le SceneManager qui gère les différentes vues
     */
    public MultiplayerModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Multiplayer", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        CustomButton backButton = new CustomButton("Back to Menu");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.addActionListener(e -> notifyObservers(this, GameMode.MAIN_SCREEN, "CHANGE_SCENE"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(backButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
