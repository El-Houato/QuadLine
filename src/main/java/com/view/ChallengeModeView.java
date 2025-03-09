package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.util.Observable;
import com.view.components.CustomButton;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class ChallengeModeView extends JPanel implements Observable {

    private final int NUMBER_OF_LEVELS = 100; // Total number of levels
    private final int LEVELS_PER_PAGE = 20; // Levels per page
    private final int LEVELS_PER_ROW = 5; // Levels per row
    private int currentPage = 0; // Current page index
    private JPanel centerPanel; // Panel to hold level buttons

    public ChallengeModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Challenge Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        // Create the center panel with level buttons
        centerPanel = new JPanel(new GridBagLayout());

        // Add title and center panel to the main panel
        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Create and add navigation buttons
        Icon prevIcon = new ImageIcon("assets/image/buttons/leftArrow.png");
        prevIcon = new ImageIcon(((ImageIcon) prevIcon).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

        Icon nextIcon = new ImageIcon("assets/image/buttons/rightArrow.png");
        nextIcon = new ImageIcon(((ImageIcon) nextIcon).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

        JButton prevButton = new JButton(prevIcon);
        prevButton.setPreferredSize(new Dimension(50, 50));
        prevButton.setBorderPainted(false);
        prevButton.setContentAreaFilled(false);

        JButton nextButton = new JButton(nextIcon);
        nextButton.setPreferredSize(new Dimension(50, 50));
        nextButton.setBorderPainted(false);
        nextButton.setContentAreaFilled(false);

        prevButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showPreviousPage();
            }
        });

        prevButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showNextPage();
            }
        });

        JPanel leftPanel = new JPanel(new GridBagLayout());
        GridBagConstraints leftGbc = new GridBagConstraints();
        leftGbc.gridx = 0;
        leftGbc.gridy = 0;
        leftGbc.weighty = 1;
        leftGbc.anchor = GridBagConstraints.CENTER;
        leftPanel.add(prevButton, leftGbc);

        JPanel rightPanel = new JPanel(new GridBagLayout());
        GridBagConstraints rightGbc = new GridBagConstraints();
        rightGbc.gridx = 0;
        rightGbc.gridy = 0;
        rightGbc.weighty = 1;
        rightGbc.anchor = GridBagConstraints.CENTER;
        rightPanel.add(nextButton, rightGbc);

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.EAST);

        // Load the first page
        updateLevelButtons();
    }

    private void showPreviousPage() {
        if (currentPage > 0) {
            currentPage--;
            updateLevelButtons();
        }
    }

    private void showNextPage() {
        int totalPages = (int) Math.ceil((double) NUMBER_OF_LEVELS / LEVELS_PER_PAGE);
        if (currentPage < totalPages - 1) {
            currentPage++;
            updateLevelButtons();
        }
    }

    private void updateLevelButtons() {
        centerPanel.removeAll(); // Clear existing buttons

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        int startLevel = currentPage * LEVELS_PER_PAGE;
        int endLevel = Math.min(startLevel + LEVELS_PER_PAGE, NUMBER_OF_LEVELS);

        for (int i = startLevel; i < endLevel; i++) {
            CustomButton button = new CustomButton("" + (i + 1));
            button.setPreferredSize(new Dimension(80, 80));
            button.putClientProperty("action", "LEVEL_" + (i + 1));
            button.addActionListener(e -> notifyObservers(this, button, "CHANGE_LEVEL"));
            gbc.gridx = (i - startLevel) % LEVELS_PER_ROW;
            gbc.gridy = (i - startLevel) / LEVELS_PER_ROW;
            centerPanel.add(button, gbc);
        }

        centerPanel.revalidate();
        centerPanel.repaint();
    }
}