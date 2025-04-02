package com.view;

import javax.swing.*;

import com.util.Observable;
import com.util.Observer;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainMenuView extends JPanel implements Observable {

    private final List<Observer> observers = new ArrayList<>();

    public MainMenuView() {
        setLayout(new BorderLayout());

        // Titre du jeu
        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        // Panneau central ajouter du contenu pour décorer le jeu
        JPanel centerPanel = new JPanel(new GridBagLayout());

        add(title, BorderLayout.NORTH);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
