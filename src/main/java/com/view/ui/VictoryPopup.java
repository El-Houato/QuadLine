package com.view.ui;

import java.awt.Font;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import java.util.ArrayList;
import java.util.List;

/**
 * A modal dialog that appears when the player wins a level.
 * Displays a congratulatory message with animated confetti and buttons
 * to retry the level or return to the main menu.
 * Plays a victory sound effect when shown.
 * 
 * @author Marc YOUNAN
 */
public class VictoryPopup extends JDialog {
    private JButton retryButton;
    private JButton quitButton;
    private List<Confetti> confettis;
    private Timer animationTimer;

    /**
     * Creates the victory popup dialog.
     * Initializes confetti animation, sound effect, buttons, and layout.
     *
     * @param parent the parent JFrame to which this dialog is modal
     */
    public VictoryPopup(JFrame parent) {
        super(parent, "Victory!", true);
        SoundManager.stop();
        SoundManager.playSoundEffect(SoundEffect.WIN_SOUND_EFFECT);

        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));
        setLayout(new BorderLayout());

        confettis = new ArrayList<>();
        generateConfettis(100);

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Semi-transparent black rounded rectangle background
                g2.setColor(new Color(0, 0, 0, 100));
                g2.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 30, 30);

                // Yellow gradient overlay rounded rectangle
                GradientPaint gradient = new GradientPaint(0, 0, new Color(241, 196, 15), getWidth(), getHeight(),
                        new Color(255, 223, 51));
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                // Draw all confetti pieces
                for (Confetti c : confettis) {
                    c.draw(g2);
                }
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel message = new JLabel("Congratulations! Level Completed!", SwingConstants.CENTER);
        message.setFont(new Font("Segoe UI", Font.BOLD, 22));
        message.setForeground(Color.WHITE);

        retryButton = createButton("Retry");
        quitButton = createButton("Back to Menu");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(retryButton);
        buttonPanel.add(quitButton);

        mainPanel.add(message, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        animatePopup();

        setSize(400, 200);
        setLocationRelativeTo(parent);

        animationTimer = new Timer(30, e -> {
            for (Confetti c : confettis) {
                c.update();
            }
            repaint();
        });
        animationTimer.start();
    }

    /**
     * Creates a styled JButton with hover and click effects.
     *
     * @param text the text to display on the button
     * @return the styled JButton
     */
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBackground(new Color(241, 196, 15));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover and press color effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 223, 51));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(241, 196, 15));
            }

            public void mousePressed(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(204, 154, 3));
            }

            public void mouseReleased(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 223, 51));
            }
        });

        return button;
    }

    /**
     * Gradually animates the popup opacity from transparent to fully opaque.
     */
    private void animatePopup() {
        Timer timer = new Timer(10, null);
        timer.addActionListener(e -> {
            float opacity = getOpacity();
            if (opacity < 1.0f) {
                setOpacity(Math.min(opacity + 0.05f, 1.0f));
            } else {
                timer.stop();
            }
        });

        setOpacity(0.0f);
        timer.start();
    }

    /**
     * Generates a specified number of confetti pieces at random positions.
     *
     * @param count number of confetti pieces to generate
     */
    private void generateConfettis(int count) {
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(400);
            int y = random.nextInt(300);
            confettis.add(new Confetti(x, y));
        }
    }

    /**
     * Sets the action listener for the retry button.
     *
     * @param action the ActionListener to add
     */
    public void setRetryAction(ActionListener action) {
        retryButton.addActionListener(action);
    }

    /**
     * Sets the action listener for the quit (back to menu) button.
     *
     * @param action the ActionListener to add
     */
    public void setMenuAction(ActionListener action) {
        quitButton.addActionListener(action);
    }

    /**
     * Inner class representing a piece of confetti.
     * Each confetti moves downward and wraps back to the top when reaching the
     * bottom.
     * 
     * @author Marc YOUNAN
     */
    private static class Confetti {
        int x, y;
        int size;
        int speedY;
        Color color;

        /**
         * Constructs a confetti piece at a specified position with random size, speed,
         * and color.
         *
         * @param x initial x position
         * @param y initial y position
         */
        public Confetti(int x, int y) {
            Random random = new Random();
            this.x = x;
            this.y = y;
            this.size = 5 + random.nextInt(10);
            this.speedY = 1 + random.nextInt(3);
            this.color = new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255));
        }

        /**
         * Updates the confetti position by moving it downward.
         * Wraps around to the top if it goes below the visible area.
         */
        public void update() {
            y += speedY;
            if (y > 300)
                y = 0;
        }

        /**
         * Draws the confetti as a filled oval with its color.
         *
         * @param g2 Graphics2D context for drawing
         */
        public void draw(Graphics2D g2) {
            g2.setColor(color);
            g2.fillOval(x, y, size, size);
        }
    }
}
