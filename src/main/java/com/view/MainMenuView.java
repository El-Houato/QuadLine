package com.view;

import javax.swing.*;
import javax.swing.Timer;

import com.util.Observable;
import com.util.Observer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;

/**
 * Main menu panel displaying the title and animated floating icons.
 * Implements the Observable interface to manage observers.
 * 
 * @author Marc YOUNAN
 */
public class MainMenuView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private final List<FloatingIcon> icons = new ArrayList<>();
    private long lastUpdateTime;

    private static final int ICON_COUNT = 40;
    private static final String ICON_PATH = "assets/image/loupe.png";

    private final Image loupeImage;

    /**
     * Inner class representing an animated floating icon (a magnifying glass).
     * Each icon moves with a velocity and wraps around the panel edges.
     */
    private class FloatingIcon {
        double x, y;    // Current position
        double vx, vy;  // Velocity components
        int size;       // Icon size (width and height)
        Image img;      // Image to draw

        /**
         * Constructs a FloatingIcon with given image, position, velocity, and size.
         *
         * @param img  The icon image.
         * @param x    Initial x position.
         * @param y    Initial y position.
         * @param vx   Velocity in x direction (pixels per second).
         * @param vy   Velocity in y direction (pixels per second).
         * @param size Size in pixels (width and height).
         */
        public FloatingIcon(Image img, double x, double y, double vx, double vy, int size) {
            this.img = img;
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.size = size;
        }

        /**
         * Updates the position of the icon based on elapsed time.
         * Wraps around the edges of the panel.
         *
         * @param deltaTime Time elapsed since last update in seconds.
         */
        public void update(double deltaTime) {
            x += vx * deltaTime;
            y += vy * deltaTime;

            if (x < -size) x = getWidth();
            if (x > getWidth()) x = -size;
            if (y < -size) y = getHeight();
            if (y > getHeight()) y = -size;
        }

        /**
         * Draws the icon on the given Graphics2D context with partial transparency.
         *
         * @param g2d Graphics2D context to draw on.
         */
        public void draw(Graphics2D g2d) {
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
            g2d.drawImage(img, (int) x, (int) y, size, size, null);
        }
    }

    /**
     * Constructs the main menu view.
     * Initializes floating icons and animation timer.
     * Adds a title label at the top.
     */
    public MainMenuView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        loupeImage = new ImageIcon(ICON_PATH).getImage();

        Random rand = new Random();
        for (int i = 0; i < ICON_COUNT; i++) {
            int size = 30 + rand.nextInt(30);
            double x = rand.nextInt(800);
            double y = rand.nextInt(600);
            double vx = (rand.nextDouble() * 80 - 40);
            double vy = (rand.nextDouble() * 80 - 40);
            icons.add(new FloatingIcon(loupeImage, x, y, vx, vy, size));
        }

        lastUpdateTime = System.currentTimeMillis();

        Timer timer = new Timer(40, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long now = System.currentTimeMillis();
                double deltaTime = (now - lastUpdateTime) / 1000.0;
                lastUpdateTime = now;
                for (FloatingIcon icon : icons) {
                    icon.update(deltaTime);
                }
                repaint();
            }
        });
        timer.start();

        JLabel title = new JLabel("QuadLine", JLabel.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 48));
        title.setForeground(new Color(230, 230, 255));
        title.setOpaque(false);
        add(title, BorderLayout.NORTH);
    }

    /**
     * Paints the component background with a dark gradient
     * and draws all floating icons on top.
     *
     * @param g The Graphics context.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color startColor = new Color(15, 15, 30);
        Color endColor = new Color(45, 45, 70);
        GradientPaint background = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
        g2d.setPaint(background);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        for (FloatingIcon icon : icons) {
            icon.draw(g2d);
        }
    }

    /**
     * Returns the list of observers attached to this observable.
     *
     * @return List of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}
