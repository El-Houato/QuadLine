package com.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import com.util.Observable;
import com.util.Observer;
import com.view.components.GifPanel;
import com.view.components.CustomButton;

public class HomeView extends JPanel implements Observable {
    private JLabel title;
    private GifPanel gifPanel;
    private JButton playButton;
    private final List<Observer> observers = new ArrayList<>();

    public HomeView() {
        setLayout(new BorderLayout());

        // Définir le titre du jeu
        title = new JLabel("QUADLINE", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(Color.WHITE);

        // Ajouter le GIF en arrière-plan
        String backgroundPath = "assets/image/HomeBackground.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

        // Ajouter la RotationTile au centre
        JLabel rotationTile = new JLabel(new ImageIcon("assets/image/rotation_tile.png"));
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(rotationTile);

        // Ajouter un bouton "Jouer"
        playButton = new CustomButton("Jouer");
        playButton.setPreferredSize(new Dimension(200, 60));
        playButton.putClientProperty("action", "START_GAME");
        playButton.addActionListener(e -> notifyObservers(this, playButton, "START_GAME"));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(playButton);

        // Ajouter les composants au panneau principal
        gifPanel.add(title, BorderLayout.NORTH);
        gifPanel.add(centerPanel, BorderLayout.CENTER);
        gifPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(gifPanel);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}

