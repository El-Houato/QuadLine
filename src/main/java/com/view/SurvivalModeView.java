package com.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.model.SceneManager;
import com.view.components.CustomButton;

public class SurvivalModeView extends JPanel {

    public SurvivalModeView(SceneManager manager) {
        this.setLayout(new BorderLayout());

        JLabel title = new JLabel("Survival Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        CustomButton tacticalButton = new CustomButton("Tactical Mode");
        tacticalButton.setPreferredSize(new Dimension(200, 50));
        /*
         * TODO: TacticalModeView so that the player can play the Tactical mode
         * tacticalButton.addActionListener(l -> manager.showScene("TacticalModeView"));
         */

        CustomButton blitzButton = new CustomButton("Blitz Mode");
        blitzButton.setPreferredSize(new Dimension(200, 50));
        /*
         * TODO: BlitzModeView so that the player can play the Blitz mode
         * tacticalButton.addActionListener(l-> manager.showScene("BlitzModeView"));
         */

        CustomButton backButton = new CustomButton("Back to Main Menu");
        backButton.setPreferredSize(new Dimension(200, 50));
        // backButton.addActionListener(l -> manager.showScene("MainMenu"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Espacement entre les boutons
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;
        centerPanel.add(tacticalButton, gbc);

        gbc.gridy = 1;
        centerPanel.add(blitzButton, gbc);

        gbc.gridy = 2;
        centerPanel.add(backButton, gbc);

        this.add(title, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);

    }

}
