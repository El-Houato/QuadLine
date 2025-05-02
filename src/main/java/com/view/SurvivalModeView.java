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

/**
 * <h1>SurvivalModeView</h1>
 * <p>
 * The <b>SurvivalModeView</b> class represents the UI for the survival mode of
 * the game. It provides options for players to choose between different
 * survival modes, such as Tactical Mode and Blitz Mode.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Displays a title for the survival mode.</li>
 * <li>Provides buttons for selecting Tactical Mode and Blitz Mode.</li>
 * <li>Implements the <code>Observable</code> interface to notify observers of
 * changes.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * SurvivalModeView survivalModeView = new SurvivalModeView();
 * JFrame frame = new JFrame();
 * frame.add(survivalModeView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author
 * @version 1.0
 */
public class SurvivalModeView extends JPanel implements Observable {

    private final List<Observer> observers = new ArrayList<>();

    /**
     * Constructs a new <b>SurvivalModeView</b> and initializes its components.
     */
    public SurvivalModeView() {
        this.setLayout(new BorderLayout());

        // Title for the survival mode
        JLabel title = new JLabel("Survival Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        // Button for Tactical Mode
        CustomButton tacticalButton = new CustomButton("Tactical Mode");
        tacticalButton.setPreferredSize(new Dimension(200, 50));
        /*
         * TODO: Implement TacticalModeView so that the player can play the Tactical
         * mode
         * tacticalButton.addActionListener(l -> manager.showScene("TacticalModeView"));
         */

        // Button for Blitz Mode
        CustomButton blitzButton = new CustomButton("Blitz Mode");
        blitzButton.setPreferredSize(new Dimension(200, 50));
        /*
         * TODO: Implement BlitzModeView so that the player can play the Blitz mode
         * blitzButton.addActionListener(l -> manager.showScene("BlitzModeView"));
         */

        // Center panel to hold the buttons
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Spacing between buttons
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add Tactical Mode button
        gbc.gridy = 0;
        centerPanel.add(tacticalButton, gbc);

        // Add Blitz Mode button
        gbc.gridy = 1;
        centerPanel.add(blitzButton, gbc);

        // Add components to the main panel
        this.add(title, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Retrieves the list of observers registered to this observable object.
     * 
     * @return A list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}