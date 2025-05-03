package com.view;

import javax.swing.*;
import com.util.Observable;
import com.util.Observer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h1>MainMenuView</h1>
 * <p>
 * The <b>MainMenuView</b> class represents the main menu screen of the game.
 * It features an animated background with moving squares and a decorative title.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 *   <li>Animated background with squares moving in random directions.</li>
 *   <li>Decorative title displayed at the top of the screen.</li>
 *   <li>Implements the <code>Observable</code> interface to notify observers if needed.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * <pre>
 * MainMenuView mainMenuView = new MainMenuView();
 * JFrame frame = new JFrame();
 * frame.add(mainMenuView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class MainMenuView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private final List<Square> squares = new ArrayList<>();
    private long lastUpdateTime;

    // Number of animated squares
    private static final int SQUARE_COUNT = 20;

    /**
     * Internal class representing an animated square.
     */
    private class Square {
        double x, y; // Position of the square
        double vx, vy; // Velocity of the square
        int size; // Size of the square

        /**
         * Constructs a new square with the specified properties.
         * 
         * @param x    The initial x-coordinate of the square.
         * @param y    The initial y-coordinate of the square.
         * @param vx   The horizontal velocity of the square.
         * @param vy   The vertical velocity of the square.
         * @param size The size of the square.
         */
        public Square(double x, double y, double vx, double vy, int size) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.size = size;
        }

        /**
         * Updates the position of the square based on its velocity and the elapsed time.
         * 
         * @param deltaTime The time elapsed since the last update, in seconds.
         */
        public void update(double deltaTime) {
            x += vx * deltaTime;
            y += vy * deltaTime;

            // Reappear on the opposite side if the square moves out of bounds
            if (x < -size) x = getWidth();
            if (x > getWidth()) x = -size;
            if (y < -size) y = getHeight();
            if (y > getHeight()) y = -size;
        }
    }

    /**
     * Constructs a new <b>MainMenuView</b> and initializes its components.
     */
    public MainMenuView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        // Initialize squares with random positions and velocities
        Random rand = new Random();
        for (int i = 0; i < SQUARE_COUNT; i++) {
            int size = 20 + rand.nextInt(21); // Size between 20 and 40
            double x = rand.nextInt(800);
            double y = rand.nextInt(600);
            double vx = (rand.nextDouble() * 120 - 60); // Velocity between -60 and +60 pixels/second
            double vy = (rand.nextDouble() * 120 - 60);
            squares.add(new Square(x, y, vx, vy, size));
        }
        lastUpdateTime = System.currentTimeMillis();

        // Animation timer: updates and repaints every 40ms (~25 FPS)
        Timer timer = new Timer(40, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long now = System.currentTimeMillis();
                double deltaTime = (now - lastUpdateTime) / 1000.0; // In seconds
                lastUpdateTime = now;
                for (Square s : squares) {
                    s.update(deltaTime);
                }
                repaint();
            }
        });
        timer.start();

        // Decorative title
        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setOpaque(false);
        add(title, BorderLayout.NORTH);
    }

    /**
     * Paints the component, including the animated background and squares.
     * 
     * @param g The Graphics object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Anti-aliasing for smooth rendering
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Static gradient background
        Color startColor = new Color(20, 20, 20);
        Color endColor = new Color(50, 50, 50);
        GradientPaint background = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
        g2d.setPaint(background);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Draw all animated squares in semi-transparent white
        g2d.setColor(new Color(255, 255, 255, 180));
        for (Square s : squares) {
            g2d.drawRect((int) s.x, (int) s.y, s.size, s.size);
        }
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