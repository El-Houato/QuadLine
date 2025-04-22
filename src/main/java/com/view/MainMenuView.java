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

public class MainMenuView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private final List<Square> squares = new ArrayList<>();
    private long lastUpdateTime;

    // Nombre de carrés animés
    private static final int SQUARE_COUNT = 20;

    // Classe interne représentant un carré animé
    private class Square {
        double x, y;
        double vx, vy;
        int size;

        public Square(double x, double y, double vx, double vy, int size) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.size = size;
        }

        public void update(double deltaTime) {
            x += vx * deltaTime;
            y += vy * deltaTime;
            // Réapparition sur le côté opposé si le carré sort du panneau
            if (x < -size) x = getWidth();
            if (x > getWidth()) x = -size;
            if (y < -size) y = getHeight();
            if (y > getHeight()) y = -size;
        }
    }

    public MainMenuView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        // Initialisation des carrés avec des positions et vitesses aléatoires
        Random rand = new Random();
        for (int i = 0; i < SQUARE_COUNT; i++) {
            int size = 20 + rand.nextInt(21); // taille entre 20 et 40
            double x = rand.nextInt(800);
            double y = rand.nextInt(600);
            // Vitesse aléatoire accélérée : entre -60 et +60 pixels/seconde
            double vx = (rand.nextDouble() * 120 - 60);
            double vy = (rand.nextDouble() * 120 - 60);
            squares.add(new Square(x, y, vx, vy, size));
        }
        lastUpdateTime = System.currentTimeMillis();

        // Timer d'animation : mise à jour et repaint toutes les 40ms (~25 FPS)
        Timer timer = new Timer(40, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long now = System.currentTimeMillis();
                double deltaTime = (now - lastUpdateTime) / 1000.0; // en secondes
                lastUpdateTime = now;
                for (Square s : squares) {
                    s.update(deltaTime);
                }
                repaint();
            }
        });
        timer.start();

        // Titre décoratif (uniquement statique ici)
        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setOpaque(false);
        add(title, BorderLayout.NORTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        // Anti-aliasing pour un rendu lisse
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fond statique en dégradé noir/gris
        Color startColor = new Color(20, 20, 20);
        Color endColor = new Color(50, 50, 50);
        GradientPaint background = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
        g2d.setPaint(background);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Dessin de tous les carrés animés en blanc semi-transparent
        g2d.setColor(new Color(255, 255, 255, 180));
        for (Square s : squares) {
            g2d.drawRect((int)s.x, (int)s.y, s.size, s.size);
        }
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}
