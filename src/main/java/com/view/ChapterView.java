package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.view.components.CustomButton;
import com.util.Observable;
import java.awt.*;

public class ChapterView extends JPanel implements Observable {

    public ChapterView(SceneManager manager, int chapterId) {
        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Espacement entre les boutons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        centerPanel.setBackground(new Color(0, 0, 0, 0)); // Transparent

        // Création dynamique des boutons pour les niveaux
        for (int i = 1; i <= 5; i++) {
            CustomButton levelButton = new CustomButton("Level " + i);
            levelButton.setPreferredSize(new Dimension(200, 50));

            // Action qui prend en compte le chapitre et le niveau
            int level = i;
            levelButton.addActionListener(e -> notifyObservers(this, GameMode.MAIN_SCREEN, "LOAD_LEVEL_" + chapterId + "_" + level));

            gbc.gridy = 5 - i; // On les empile du bas vers le haut
            centerPanel.add(levelButton, gbc);
        }

        add(centerPanel, BorderLayout.CENTER);
    }
}
