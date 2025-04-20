package com.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.SceneManager;
import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;
import com.util.json.JSONFileManager;
import com.util.sound.SoundManager;
import com.util.theme.ChristmasTheme;
import com.util.theme.DefaultTheme;
import com.util.theme.HalloweenTheme;
import com.util.theme.Theme;
import com.util.theme.ThemeManager;
import com.util.theme.ValentineTheme;
import com.view.components.CustomSpinner;

public class SettingsView extends JPanel implements Observable, ThemeObserver {
    private SceneManager sceneManager;
    private ThemeManager themeManager;
    private JLabel title;
    private JSlider musicSlider;
    private JSlider soundSlider;

    private JComboBox<String> themeComboBox;

    private CustomSpinner<Dimension> dimensionSpinner;
    private final List<Observer> observers = new ArrayList<>();

    private final Map<String, Theme> availableThemes = Map.of(
    "Default", new DefaultTheme(),
    "Christmas", new ChristmasTheme(),
    "Halloween", new HalloweenTheme(),
    "Valentine", new ValentineTheme()
    );


    // Liste des tailles de fenêtres
    private final ArrayList<Dimension> screenSizes = new ArrayList<>(
            List.of(
                    new Dimension(800, 600),
                    new Dimension(1024, 768),
                    new Dimension(1280, 720),
                    new Dimension(1920, 1080) // Résolution Full HD pour l'exemple
            ));

    public SettingsView(SceneManager sceneManager, ThemeManager themeManager) {
        this.sceneManager = sceneManager;
        this.themeManager = themeManager;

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
                    SaveDimension(newDimension.width, newDimension.height);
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
            SaveMusic(musicSlider.getValue());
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
            SaveEffect(soundSlider.getValue());
        });
        slidersPanel.add(soundSlider);

        add(slidersPanel);

        // Bouton EXIT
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
        exitButton.addActionListener(e -> {
            notifyObservers(this, this.sceneManager.prevGameState, "CHANGE_GAMESTATE");
        });

        add(Box.createRigidArea(new Dimension(0, 20)));
        JPanel exitPanel = new JPanel();
        exitPanel.setOpaque(false);
        exitPanel.add(exitButton);
        add(exitPanel);

         //!THEME
        JPanel themePanel = new JPanel();
        themePanel.setOpaque(false);
        themePanel.setLayout(new BoxLayout(themePanel, BoxLayout.Y_AXIS));
        themePanel.setBorder(new EmptyBorder(10, 0, 20, 0));

        JLabel themeLabel = new JLabel("Select Theme", JLabel.CENTER);
        themeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        themeLabel.setForeground(Color.WHITE);
        themeLabel.setAlignmentX(CENTER_ALIGNMENT);
        themePanel.add(themeLabel);
        themePanel.add(Box.createRigidArea(new Dimension(0, 10)));

        themeComboBox = new JComboBox<>(
            availableThemes.keySet().toArray(new String[0])
        );
        themeComboBox.setMaximumSize(new Dimension(200, 30));
        themeComboBox.setAlignmentX(CENTER_ALIGNMENT);
        themePanel.add(themeComboBox);
        themePanel.add(Box.createRigidArea(new Dimension(0, 10)));

        themeComboBox.addActionListener(e -> {
            String selected = (String) themeComboBox.getSelectedItem();
            SaveTheme(selected);
            Theme selectedTheme = availableThemes.get(selected);
            this.themeManager.setTheme(selectedTheme);
        });
        add(themePanel);

        // -- Définir le thème par défaut au démarrage
        String defaultThemeName = readTheme(); // adapte si nécessaire
        themeComboBox.setSelectedItem(defaultThemeName);
        Theme defaultTheme = availableThemes.get(defaultThemeName);
        if (defaultTheme != null) {
            this.themeManager.setTheme(defaultTheme);
        }
    }

    private JSlider createStyledSlider(int initialValue) {
        JSlider slider = new JSlider(0, 100, initialValue);
        slider.setDoubleBuffered(true);
        slider.setOpaque(true);
        slider.setBackground(new Color(20, 20, 40));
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

    @Override
    public void onThemeChanged(Theme newTheme) {
        setBackground(newTheme.getButtonColor());
        title.setForeground(newTheme.getTitleColor());

        // Trouver le nom du thème sélectionné
        availableThemes.forEach((name, theme) -> {
            if (theme.getClass().equals(newTheme.getClass())) {
                themeComboBox.setSelectedItem(name);
            }
        });
    
        repaint();
    }

    private static float readMusic() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        float music = (float) reader.read("settings.audio.music");
        return music;
    }

    private static float readEffects() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        float effect = (float) reader.read("settings.audio.effect");
        return effect;
    }

    private static String readTheme() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        String theme = (String) reader.read("settings.theme");
        return theme;
    }

    private void SaveDimension(int width, int height){
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.dimension.width", width);
        writer.writeLine("settings.dimension.height", height);
    }

    private void SaveMusic(float music){
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.audio.music", music);
    }

    private void SaveEffect(float effect){
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.audio.effect", effect);
    }

    private void SaveTheme(String theme){
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.theme", theme);
    }
}
