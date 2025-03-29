package com.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import com.SceneManager;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;
import com.view.components.CustomSpinner;

public class SettingsView extends JPanel implements Observable {
    private SceneManager sceneManager;
    private JLabel title;
    private JSlider musicSlider;
    private JSlider soundSlider;
    private CustomSpinner<Dimension> dimensionSpinner;
    private final List<Observer> observers = new ArrayList<>();

    // Liste des tailles de fenêtres
    private final ArrayList<Dimension> screenSizes = new ArrayList<>(
            List.of(
                    new Dimension(800, 600),
                    new Dimension(1024, 768),
                    new Dimension(1280, 720),
                    new Dimension(1920, 1080) // Résolution Full HD pour l'exemple
            ));

    public SettingsView(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
        // Fond dégradé, marges et layout vertical
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Titre stylisé
        title = new JLabel("SETTINGS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setBorder(new EmptyBorder(10, 0, 20, 0));
        add(title);

        // Panel pour le spinner (dimensions)
        JPanel spinnerPanel = new JPanel();
        spinnerPanel.setOpaque(false);
        spinnerPanel.setLayout(new BoxLayout(spinnerPanel, BoxLayout.Y_AXIS));
        spinnerPanel.setBorder(new EmptyBorder(10, 0, 20, 0));

        JLabel dimensionLabel = new JLabel("Screen Dimension", JLabel.CENTER);
        dimensionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        dimensionLabel.setForeground(Color.WHITE);
        dimensionLabel.setAlignmentX(CENTER_ALIGNMENT);
        spinnerPanel.add(dimensionLabel);
        spinnerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        dimensionSpinner = new CustomSpinner<>(
                screenSizes,
                (newDimension) -> {
                    if (newDimension.width == 1920 && newDimension.height == 1080) {
                        goFullScreen(this.sceneManager);
                    } else {
                        this.sceneManager.setSize(newDimension);
                        this.sceneManager.setLocationRelativeTo(null);
                    }
                },
                (dimension) -> dimension.width + " x " + dimension.height);
        spinnerPanel.add(dimensionSpinner);
        add(spinnerPanel);

        // Panel pour les sliders
        JPanel slidersPanel = new JPanel();
        slidersPanel.setOpaque(false);
        slidersPanel.setLayout(new BoxLayout(slidersPanel, BoxLayout.Y_AXIS));
        slidersPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Slider pour le volume de la musique
        JLabel musicLabel = new JLabel("Music Volume", JLabel.CENTER);
        musicLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        musicLabel.setForeground(Color.WHITE);
        musicLabel.setAlignmentX(CENTER_ALIGNMENT);
        slidersPanel.add(musicLabel);
        slidersPanel.add(Box.createRigidArea(new Dimension(0, 5)));

        musicSlider = createStyledSlider((int) (SoundManager.getMusicVolume() * 100));
        musicSlider.addChangeListener(e -> {
            float volume = musicSlider.getValue() / 100f;
            SoundManager.setMusicVolume(volume);
        });
        slidersPanel.add(musicSlider);
        slidersPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Slider pour le volume des effets sonores
        JLabel soundLabel = new JLabel("Sound Effects Volume", JLabel.CENTER);
        soundLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        soundLabel.setForeground(Color.WHITE);
        soundLabel.setAlignmentX(CENTER_ALIGNMENT);
        slidersPanel.add(soundLabel);
        slidersPanel.add(Box.createRigidArea(new Dimension(0, 5)));

        soundSlider = createStyledSlider((int) (SoundManager.getSoundEffectVolume() * 100));
        soundSlider.addChangeListener(e -> {
            float volume = soundSlider.getValue() / 100f;
            SoundManager.setSoundEffectVolume(volume);
        });
        slidersPanel.add(soundSlider);

        add(slidersPanel);

        // Bouton EXIT stylé
        JButton exitButton = new JButton("EXIT");
        exitButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(135, 206, 250));
        exitButton.setOpaque(true);
        exitButton.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
        exitButton.setFocusPainted(false);
        exitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exitButton.setBackground(new Color(70, 130, 180));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exitButton.setBackground(new Color(135, 206, 250));
            }
        });
        // Action du bouton EXIT : revenir à l'état précédent
        exitButton.addActionListener(e -> {
            // Supposons que SceneManager possède une méthode pour revenir à l'état
            // précédent.
            // Remplacez 'setState(getPreviousState())' par votre logique.
            notifyObservers(this, this.sceneManager.prevGameState, "CHANGE_GAMESTATE");
        });

        // Ajout d'un espace vertical et du bouton dans un panneau transparent
        add(Box.createRigidArea(new Dimension(0, 20)));
        JPanel exitPanel = new JPanel();
        exitPanel.setOpaque(false);
        exitPanel.add(exitButton);
        add(exitPanel);

    }

    // Création d'un slider stylisé
    private JSlider createStyledSlider(int initialValue) {
        JSlider slider = new JSlider(0, 100, initialValue);
        slider.setDoubleBuffered(true);
        slider.setOpaque(true); // Passe le slider en opaque pour éviter les artefacts
        slider.setBackground(new Color(20, 20, 40)); // Choisis une couleur qui se fond avec ton fond dégradé
        slider.setMajorTickSpacing(25);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setForeground(Color.WHITE);
        slider.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return slider;
    }

    // Méthode pour passer la fenêtre en mode plein écran réel
    private void goFullScreen(JFrame frame) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        if (gd.isFullScreenSupported()) {
            frame.dispose();
            gd.setFullScreenWindow(frame);
            frame.setVisible(true);
        } else {
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setVisible(true);
        }
    }

    // Pour dessiner le fond dégradé
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Appel en premier pour éviter les bavures
        Graphics2D g2d = (Graphics2D) g.create();
        int w = getWidth();
        int h = getHeight();
        Color color1 = new Color(20, 20, 40);
        Color color2 = new Color(0, 0, 0);
        g2d.setPaint(new GradientPaint(0, 0, color1, 0, h, color2));
        g2d.fillRect(0, 0, w, h);
        g2d.dispose();
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}
