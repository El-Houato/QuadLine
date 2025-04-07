package com.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.util.Observable;
import com.util.Observer;
import com.view.components.CustomButton;

public class SurvivalModeView extends JPanel implements Observable {

    private final List<Observer> observers = new ArrayList<>();

    public SurvivalModeView() {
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

        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Espacement entre les boutons
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;
        centerPanel.add(tacticalButton, gbc);

        gbc.gridy = 1;
        centerPanel.add(blitzButton, gbc);

        this.add(title, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);

    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
