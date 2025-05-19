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
public class MainMenuView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private final List<FloatingIcon> icons = new ArrayList<>();
    private long lastUpdateTime;

    private static final int ICON_COUNT = 40;
    private static final String ICON_PATH = "assets/image/loupe.png"; 

    private final Image loupeImage;

    /**
     * Classe interne représentant une icône animée (loupe ici)
     */
    private class FloatingIcon {
        double x, y, vx, vy;
        int size;
        Image img;

        public FloatingIcon(Image img, double x, double y, double vx, double vy, int size) {
            this.img = img;
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.size = size;
        }

        public void update(double deltaTime) {
            x += vx * deltaTime;
            y += vy * deltaTime;

            if (x < -size) x = getWidth();
            if (x > getWidth()) x = -size;
            if (y < -size) y = getHeight();
            if (y > getHeight()) y = -size;
        }

        public void draw(Graphics2D g2d) {
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
            g2d.drawImage(img, (int) x, (int) y, size, size, null);
        }
    }

    public MainMenuView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        // 💾 Chargement de l’image
        loupeImage = new ImageIcon(ICON_PATH).getImage();

        // 🎲 Création des icônes flottantes
        Random rand = new Random();
        for (int i = 0; i < ICON_COUNT; i++) {
            int size = 30 + rand.nextInt(30); // Taille entre 30 et 60
            double x = rand.nextInt(800);
            double y = rand.nextInt(600);
            double vx = (rand.nextDouble() * 80 - 40);
            double vy = (rand.nextDouble() * 80 - 40);
            icons.add(new FloatingIcon(loupeImage, x, y, vx, vy, size));
        }

        lastUpdateTime = System.currentTimeMillis();

        // 🕒 Timer d'animation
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

        // 🧩 Titre
        JLabel title = new JLabel("QuadLine", JLabel.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 48));
        title.setForeground(new Color(230, 230, 255));
        title.setOpaque(false);
        add(title, BorderLayout.NORTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // 🔮 Fond sombre mystérieux
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color startColor = new Color(15, 15, 30);
        Color endColor = new Color(45, 45, 70);
        GradientPaint background = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
        g2d.setPaint(background);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // 🔍 Dessin des icônes flottantes
        for (FloatingIcon icon : icons) {
            icon.draw(g2d);
        }
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}
