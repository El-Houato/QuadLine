package com.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

import com.util.Observable;
import com.util.Observer;
import com.view.components.CustomButton;

/**
 * <h1>CustomLevelsView</h1>
 * <p>
 * The <b>CustomLevelsView</b> class represents the UI for the survival mode of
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
 * CustomLevelsView customLevelView = new CustomLevelsView();
 * JFrame frame = new JFrame();
 * frame.add(customLevelView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Mohamed Ibrir
 * @author Ouahid HOUAT
 * @version 2.0
 */
public class CustomLevelsView extends JPanel implements Observable {

    private final List<Observer> observers = new ArrayList<>();
    private JPanel centerPanel;
    private JScrollPane scrollPane;
    private BufferedImage backgroundImage;

    /**
     * Constructs a new <b>CustomLevelsView</b> and initializes its components.
     */
    public CustomLevelsView() {
        this.setLayout(new BorderLayout());

        try {
        backgroundImage = ImageIO.read(new File("assets/image/CustomLevel.png"));
        } catch (Exception e) {
            e.printStackTrace(); 
        }

        JLabel title = new JLabel("Custom Level", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        centerPanel = new JPanel(new GridBagLayout());

        scrollPane = new JScrollPane(centerPanel);
        scrollPane.setBorder(null); // Optionnel : enlève la bordure
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Pour un scroll plus fluide

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        // Lister les fichiers json du dossier assets/levelfromeditor
        File levelsDir = new File("assets/levelfromeditor");
        File[] levelFiles = levelsDir.listFiles((dir, name) -> name.endsWith(".json"));

        if (levelFiles != null) {
            for (File file : levelFiles) {
                String levelName = file.getName().replace(".json", "");
                CustomButton levelButton = new CustomButton(levelName);
                levelButton.setPreferredSize(new Dimension(250, 50));
                levelButton.addActionListener(e -> notifyObservers(this, file.getName(), "LOAD_LEVEL"));
                centerPanel.add(levelButton, gbc);
                gbc.gridy++;
            }
        } else {
            JLabel noLevelLabel = new JLabel("Aucun niveau trouvé dans le dossier éditeur.");
            centerPanel.add(noLevelLabel, gbc);
        }

        this.add(title, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
        centerPanel.setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        title.setOpaque(false);

        refreshLevelList();
    }

    /**
     * Recharge la liste des niveaux disponibles depuis le dossier
     * assets/levelfromeditor.
     * À appeler à chaque fois que la vue doit être affichée.
     */
    public void refreshLevelList() {
        centerPanel.removeAll();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        File levelsDir = new File("assets/levelfromeditor");
        File[] levelFiles = levelsDir.listFiles((dir, name) -> name.endsWith(".json"));

        if (levelFiles != null && levelFiles.length > 0) {
            for (File file : levelFiles) {
                String levelName = file.getName().replace(".json", "");
                CustomButton levelButton = new CustomButton(levelName);
                levelButton.setPreferredSize(new Dimension(250, 50));
                levelButton.addActionListener(e -> notifyObservers(this, file.getName(), "LOAD_LEVEL"));
                centerPanel.add(levelButton, gbc);
                gbc.gridy++;
            }
        } else {
            JLabel noLevelLabel = new JLabel("Aucun niveau trouvé dans le dossier éditeur.");
            centerPanel.add(noLevelLabel, gbc);
        }

        centerPanel.revalidate();
        centerPanel.repaint();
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}