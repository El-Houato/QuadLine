package com.view;

import javax.swing.*;

import com.util.Observable;
import com.util.Observer;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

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
    private final List<Observer> observers = new ArrayList<>();

    public MultiplayerModeView() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Multiplayer", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}
