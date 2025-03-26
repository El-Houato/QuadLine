package com.view.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VictoryPopup extends JDialog {
    public VictoryPopup(JFrame parent) {
        super(parent, "Victoire !", true); // true = bloque les actions en arrière-plan

        setLayout(new BorderLayout());
        JLabel message = new JLabel("🎉 Bravo ! Niveau terminé ! 🎉", SwingConstants.CENTER);
        message.setFont(new Font("Arial", Font.BOLD, 16));

        // Boutons
        JButton retryButton = new JButton("🔄 Recommencer");
        JButton quitButton = new JButton("🚪 Quitter");

        retryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Ferme la fenêtre
                parent.dispose(); // Ferme aussi la fenêtre du jeu
                // TODO : Ajouter la logique pour relancer un niveau
            }
        });

        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Ferme totalement le jeu
            }
        });

        // Panel boutons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(retryButton);
        buttonPanel.add(quitButton);

        add(message, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setSize(300, 150);
        setLocationRelativeTo(parent); // Centre le pop-up
    }
}
