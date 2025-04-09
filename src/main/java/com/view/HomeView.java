package com.view;

import javax.swing.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import com.view.ui.LevelView;
import com.LevelManager;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;
import com.util.graph.Node;
import com.view.components.*;

import com.core.segments.*;
import com.core.tiles.Tile;
import com.core.graph.*;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class HomeView extends JPanel implements Observable {
    private GifPanel gifPanel;
    private JButton playButton;
    private LevelView levelView;
    private final List<Observer> observers = new ArrayList<>();

    private Level level;

    private int currentSide = 0;

    public HomeView() {
        setLayout(new BorderLayout());

        String backgroundPath = "assets/image/HomeBackground.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

        this.level = LevelManager.loadLevel(0);

        levelView = new LevelView(this.level);
        levelView.setOpaque(false);
        levelView.setBackground(new Color(0, 0, 0, 0)); // Couleur complètement transparente

        // Ajouter un bouton "Jouer"
        playButton = new CustomButton("Jouer");
        playButton.setPreferredSize(new Dimension(200, 60));
        
        playButton.addActionListener(e -> {
            System.out.println("Bouton Jouer cliqué !"); // DEBUG
            notifyObservers(this, playButton, "START_GAME");
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(playButton);

        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                final Graphics2D g2d = (Graphics2D) g;
                Tile tile =    HomeView.this.level.getTile(0, 0);

                TileComponent.paintComponent(
                    g2d,
                    gifPanel.getWidth()/2 - 75,
                    gifPanel.getHeight()/2 - 75,
                    150,
                    tile
                );

                Segment segment = null;
                QuadLineNode nodeWithSegment = null;
                QuadLineGarageNode garageNode = null;

                for (Node node : level.getGraph().getNodes()) {
                    if (node.getCurrentContent() instanceof Segment) {
                        segment = (Segment) node.getCurrentContent();
                        nodeWithSegment = (QuadLineNode) node;
                        break;
                    } if (node instanceof QuadLineGarageNode){
                        garageNode = (QuadLineGarageNode) node; 
                    }
                }
                if (segment != null && nodeWithSegment != null) {
                    SegmentComponent.paintComponent(
                        g2d,
                        currentSide,
                        gifPanel.getWidth()/2 - 75,
                        gifPanel.getHeight()/2 - 75,
                        new QuadLineNode(
                            (HomeView.this.currentSide - 1) % 2 == 1 ? HomeView.this.currentSide - 1 : 0,
                            (HomeView.this.currentSide - 1) % 2 == 0 ? HomeView.this.currentSide - 1 : 0
                        ),
                        150,
                        segment
                    );
                }
                if (garageNode instanceof QuadLineGarageNode){
                    GarageComponent.paintComponent(
                        g2d,
                        currentSide,
                        gifPanel.getWidth()/2 - 75,
                        gifPanel.getHeight()/2 - 75,
                        garageNode,
                        150,
                        ((QuadLineGarageNode) garageNode).getSegmentTypeAccepted()
                    );
                }
            }
        };

        centerPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Point clickCoords = e.getPoint();

                final int x = (int) (clickCoords.getX() - gifPanel.getWidth()/2 - 75) / 75;
                final int y = (int) (clickCoords.getY() - gifPanel.getHeight()/2 - 75) / 75;

                System.out.println("(" + x + ", " + y + ")");

                if (x < -1 || x > 0 || y < -1 || y > 1) return;

                HomeView.this.currentSide = (HomeView.this.currentSide + 1) % 4;

                HomeView.this.revalidate();
                HomeView.this.repaint();
            }
        });

        centerPanel.setPreferredSize(new Dimension(
            gifPanel.getWidth(),
            gifPanel.getHeight()
        ));

        centerPanel.setOpaque(false);

        gifPanel.add(centerPanel, BorderLayout.CENTER);
        gifPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(gifPanel);

    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }    
}

