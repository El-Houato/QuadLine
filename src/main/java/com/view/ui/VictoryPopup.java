package com.view.ui;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VictoryPopup extends JDialog {
    private JButton retryButton ;  
    private JButton quitButton ;
    public VictoryPopup(JFrame parent) {
        super(parent, "Victoire !", true);

        setLayout(new BorderLayout());
        JLabel message = new JLabel(" Bravo ! Niveau terminé ! ", SwingConstants.CENTER);
        message.setFont(new Font("Arial", Font.BOLD, 16));

        // Boutons
        this.retryButton = new JButton("Recommencer");
        this.quitButton = new JButton("Quitter");

        // Panel boutons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(retryButton);
        buttonPanel.add(quitButton);

        add(message, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setSize(300, 150);
        setLocationRelativeTo(parent); 
    }

    public void setRetryAction(ActionListener action) {
        this.retryButton.addActionListener(action);
    }

    public void setMenuAction(ActionListener action) {
        this.quitButton.addActionListener(action);
    }
}
