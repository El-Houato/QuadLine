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

/**
 * <h1>SettingsView</h1>
 * <p>
 * The <b>SettingsView</b> class represents the settings screen of the game.
 * It allows players to adjust various settings such as screen resolution,
 * music and sound effect volumes, and themes.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Adjustable screen resolution with a spinner.</li>
 * <li>Sliders for music and sound effect volumes.</li>
 * <li>Theme selection with a dropdown menu.</li>
 * <li>Customizable UI with gradient backgrounds and styled components.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * SceneManager sceneManager = new SceneManager();
 * ThemeManager themeManager = new ThemeManager();
 * SettingsView settingsView = new SettingsView(sceneManager, themeManager);
 * JFrame frame = new JFrame();
 * frame.add(settingsView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @author Marc YOUNAN
 * @version 1.0
 */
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
            "Valentine", new ValentineTheme());

    // List of screen sizes
    private final ArrayList<Dimension> screenSizes = new ArrayList<>(
            List.of(
                    new Dimension(800, 600),
                    new Dimension(1024, 768),
                    new Dimension(1280, 720),
                    new Dimension(1920, 1080) // Full HD resolution
            ));

    /**
     * Constructs a new <b>SettingsView</b> and initializes its components.
     * 
     * @param sceneManager The scene manager for handling screen transitions.
     * @param themeManager The theme manager for applying themes.
     */
    public SettingsView(SceneManager sceneManager, ThemeManager themeManager) {
        this.sceneManager = sceneManager;
        this.themeManager = themeManager;

        // Fond dégradé, marges et layout vertical
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Title
        title = new JLabel("SETTINGS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setBorder(new EmptyBorder(10, 0, 20, 0));
        add(title);

        // Screen resolution spinner
        JPanel spinnerPanel = createSpinnerPanel();
        add(spinnerPanel);

        // Volume sliders
        JPanel slidersPanel = createSlidersPanel();
        add(slidersPanel);

        // Theme selection dropdown
        JPanel themePanel = createThemePanel();
        add(themePanel);

        // Exit button
        JPanel exitPanel = createExitButtonPanel();
        add(exitPanel);

        // Set default theme on startup
        String defaultThemeName = "Default";
        themeComboBox.setSelectedItem(defaultThemeName);
        Theme defaultTheme = availableThemes.get(defaultThemeName);
        if (defaultTheme != null) {
            this.themeManager.setTheme(defaultTheme);
        }
    }

    /**
     * Creates a panel for the screen resolution spinner.
     * 
     * @return A JPanel containing the spinner and its label.
     */
    private JPanel createSpinnerPanel() {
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
                getMatchingDimensionFromList(),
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

        return spinnerPanel;
    }

    /**
     * Creates a panel for the volume sliders.
     * 
     * @return A JPanel containing the sliders and their labels.
     */
    private JPanel createSlidersPanel() {
        JPanel slidersPanel = new JPanel();
        slidersPanel.setOpaque(false);
        slidersPanel.setLayout(new BoxLayout(slidersPanel, BoxLayout.Y_AXIS));
        slidersPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Music volume slider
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

        // Sound effects volume slider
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

        return slidersPanel;
    }

    /**
     * Creates a panel for the theme selection dropdown.
     * 
     * @return A JPanel containing the dropdown and its label.
     */
    private JPanel createThemePanel() {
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
                availableThemes.keySet().toArray(new String[0]));
        themeComboBox.setMaximumSize(new Dimension(200, 30));
        themeComboBox.setAlignmentX(CENTER_ALIGNMENT);
        themeComboBox.addActionListener(e -> {
            String selected = (String) themeComboBox.getSelectedItem();
            Theme selectedTheme = availableThemes.get(selected);
            this.themeManager.setTheme(selectedTheme);
        });
        themePanel.add(themeComboBox);

        return themePanel;
    }

    /**
     * Creates a panel for the exit button.
     * 
     * @return A JPanel containing the exit button.
     */
    private JPanel createExitButtonPanel() {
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

        JPanel exitPanel = new JPanel();
        exitPanel.setOpaque(false);
        exitPanel.add(exitButton);
        add(exitPanel);

        // !THEME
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
                availableThemes.keySet().toArray(new String[0]));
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
        return exitPanel;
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

    /**
     * Switches the application to full-screen mode.
     * 
     * @param frame The JFrame to set to full-screen mode.
     */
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

    /**
     * Paints the gradient background for the settings view.
     * 
     * @param g The Graphics object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        int w = getWidth();
        int h = getHeight();
        Color color1 = new Color(20, 20, 40);
        Color color2 = new Color(0, 0, 0);
        g2d.setPaint(new GradientPaint(0, 0, color1, 0, h, color2));
        g2d.fillRect(0, 0, w, h);
        g2d.dispose();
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

    /**
     * Updates the settings view when the theme changes.
     * 
     * @param newTheme The new theme to apply.
     */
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

    private Dimension getMatchingDimensionFromList() {
        Dimension current = new Dimension(readWidth(), readHeight());
        for (Dimension dim : screenSizes) {
            if (dim.width == current.width && dim.height == current.height) {
                return dim;
            }
        }
        return screenSizes.get(0); // fallback
    }

    private static String readTheme() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        String theme = (String) reader.read("settings.theme");
        return theme;
    }

    private void SaveDimension(int width, int height) {
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.dimension.width", width);
        writer.writeLine("settings.dimension.height", height);
    }

    private void SaveTheme(String theme) {
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.theme", theme);
    }

    private static int readHeight() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        int height = (int) reader.read("settings.dimension.height");
        return height;
    }

    private static int readWidth() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        int width = (int) reader.read("settings.dimension.width");
        return width;
    }
}