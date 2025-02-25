package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.util.Observable;
import com.view.components.CustomButton;
import com.view.components.GifPanel;
import java.awt.*;

public class StoryModeView extends JPanel implements Observable {
    private ChapterView chapterView;
    private JLabel title;
    private GifPanel gifPanel;
    
    private int chapterId;

    public StoryModeView(SceneManager manager) {
        this.chapterId = 0; // Stocke l’ID du chapitre
        setLayout(new BorderLayout());

        // Définir le titre dynamique
        title = new JLabel("Chapter " + chapterId, JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        // Bouton retour
        CustomButton backButton = new CustomButton("Back to Menu");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.addActionListener(e -> notifyObservers(this, SceneManager.GameMode.MAIN_SCREEN, "CHANGE_SCENE"));

        // Définir le background dynamique
        String backgroundPath = "assets/image/Chapter" + chapterId + "Background.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

        // Panneau nord (titre)
        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.setOpaque(false);
        northPanel.add(title);
        gifPanel.add(northPanel, BorderLayout.NORTH);

        // Panneau sud (bouton retour)
        JPanel southPanel = new JPanel(new FlowLayout());
        southPanel.setOpaque(false);
        southPanel.add(backButton);
        gifPanel.add(southPanel, BorderLayout.SOUTH);

        // Création du panneau des niveaux pour ce chapitre
        chapterView = new ChapterView(manager, chapterId);
        gifPanel.add(chapterView, BorderLayout.CENTER);

        add(gifPanel);
    }
}
