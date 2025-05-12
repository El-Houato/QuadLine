package com.view.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicProgressBarUI;

import com.view.components.GifPanel;

/**
 * <h1>LoadingScreen</h1>
 * <p>
 * The <b>LoadingScreen</b> class is a custom JPanel that displays a loading
 * screen
 * with an animated GIF, a progress bar, and optional messages. It is designed
 * to provide a visually appealing and functional loading interface.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Displays an animated GIF as the central element.</li>
 * <li>Includes a customizable progress bar with gradient styling.</li>
 * <li>Supports dynamic updates to progress and messages.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * LoadingScreen loadingScreen = new LoadingScreen();
 * loadingScreen.setProgress(50);
 * loadingScreen.setMessage("Loading assets...");
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class LoadingScreen extends JPanel {

    private JPanel southPanel;
    private JProgressBar progressBar;
    private GifPanel gifPanel;
    private JLabel progressLabel;

    /**
     * Constructs a new <b>LoadingScreen</b> with default settings.
     * Initializes the components and applies custom styling.
     */
    public LoadingScreen() {
        super();
        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 40));

        initComponents();
        setupStyling();
    }

    /**
     * Initializes the components of the loading screen, including the GIF panel,
     * progress bar, and progress label.
     */
    private void initComponents() {
        // Central panel with animated GIF
        this.gifPanel = new GifPanel("assets/image/loading.gif");

        // Bottom panel with progress bar
        this.southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(new Color(40, 40, 50));
        southPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 30, 50));

        // Progress bar
        this.progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(false);

        // Label for percentage
        this.progressLabel = new JLabel("0%", SwingConstants.CENTER);
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressLabel.setForeground(Color.WHITE);

        // Assemble components
        JPanel progressContainer = new JPanel(new BorderLayout());
        progressContainer.setBackground(new Color(40, 40, 50));
        progressContainer.add(progressBar, BorderLayout.CENTER);
        progressContainer.add(progressLabel, BorderLayout.EAST);
        progressLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        southPanel.add(progressContainer, BorderLayout.CENTER);

        add(gifPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }

    /**
     * Applies custom styling to the progress bar, including gradient colors and
     * rounded corners.
     */
    private void setupStyling() {
        progressBar.setUI(new BasicProgressBarUI() {
            @Override
            protected void paintDeterminate(Graphics g, JComponent c) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Background
                g2d.setColor(new Color(60, 60, 70));
                g2d.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 10, 10);

                // Progress
                int width = (int) (c.getWidth() * getProgress() / 100f);
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(80, 160, 255),
                        width, 0, new Color(100, 180, 255));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, width, c.getHeight(), 10, 10);

                // Border
                g2d.setColor(new Color(100, 100, 120));
                g2d.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 10, 10);

                g2d.dispose();
            }
        });

        progressBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        progressBar.setPreferredSize(new Dimension(0, 20));
    }

    /**
     * Updates the progress value of the progress bar and the associated label.
     * 
     * @param value The new progress value (0-100).
     */
    public void setProgress(int value) {
        progressBar.setValue(value);
        progressLabel.setText(value + "%");
    }

    /**
     * Sets the progress bar to indeterminate mode and updates the label
     * accordingly.
     * 
     * @param indeterminate <code>true</code> to enable indeterminate mode,
     *                      <code>false</code> otherwise.
     */
    public void setIndeterminate(boolean indeterminate) {
        progressBar.setIndeterminate(indeterminate);
        progressLabel.setText(indeterminate ? "Loading..." : progressBar.getValue() + "%");
    }

    /**
     * Displays a custom message above the progress bar.
     * 
     * @param message The message to display.
     */
    public void setMessage(String message) {
        if (message != null) {
            JLabel messageLabel = new JLabel(message, SwingConstants.CENTER);
            messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            messageLabel.setForeground(new Color(180, 180, 180));
            southPanel.add(messageLabel, BorderLayout.NORTH);
        }
    }

    /**
     * Retrieves the current progress value of the progress bar.
     * 
     * @return The current progress value (0-100).
     */
    public int getProgress() {
        return this.progressBar.getValue();
    }
}