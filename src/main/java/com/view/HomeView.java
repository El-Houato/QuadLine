package com.view;

import javax.swing.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import com.GameEngine.GameState;
import com.LevelManager;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;
import com.util.theme.Theme;
import com.view.components.*;

import com.core.segments.*;
import com.core.tiles.Tile;
import com.core.graph.*;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class HomeView extends JPanel implements Observable, ThemeObserver {
    private GifPanel gifPanel;
    private final List<Observer> observers = new ArrayList<>();

    private Level level;

    public HomeView() {
        setLayout(new BorderLayout());

        String backgroundPath = "assets/image/HomeBackground.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

        this.level = LevelManager.loadLevel(0);
        Runnable checkLevelSolved = () -> {
            if (level.getGraph().isLevelSolved()) {
                notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE");
            }
        };
        
        this.level.addObserver((Observable, o, event) -> checkLevelSolved.run());
        checkLevelSolved.run(); 
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                Tile tile = level.getTile(0, 0);
                if (tile == null) return;

                int tileSize = 150;
                int coordX = gifPanel.getWidth() / 2 - tileSize/2;
                int coordY = gifPanel.getHeight() / 2 - tileSize/2;

                TileComponent.paintComponent(
                    g2d,
                    coordX,
                    coordY,
                    tileSize,
                    tile
                );

                QuadLineNode[] edges = tile.getEdges();
                ArrayList<QuadLineNode> visited = new ArrayList<>();
                for (int k = 0; k < edges.length; k++){
                    QuadLineNode node = edges[k];
                    if (node == null || visited.contains(node)) continue;
                    visited.add(node);

                    if (node instanceof QuadLineGarageNode){
                        QuadLineGarageNode garageNode = (QuadLineGarageNode) node;
                        GarageComponent.paintComponent(
                            g2d,
                            k,
                            coordX,
                            coordY,
                            garageNode,
                            150,
                            ((QuadLineGarageNode) garageNode).getSegmentTypeAccepted()
                        );
                    }

                    if (node.getCurrentContent() instanceof Segment){
                        Segment segment = node.getCurrentContent();
                        SegmentComponent.paintComponent(
                            g2d,
                            k,
                            coordX,
                            coordY,
                            node,
                            tileSize,
                            segment
                        );
                    }
                }
            }
        };

        centerPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Point clickCoords = e.getPoint();

                final int x = (int) (clickCoords.getX() - gifPanel.getWidth()/2 - 75) / 75;
                final int y = (int) (clickCoords.getY() - gifPanel.getHeight()/2 - 75) / 75;

                if (x < -1 || x > 0 || y < -1 || y > 1) return;

                level.execute(0, 0, level.getUndoRedoModel());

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

        add(gifPanel);

    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }    

    @Override
    public void onThemeChanged(Theme theme){
        System.out.println("HomeView changed");
        if (gifPanel != null) {
            gifPanel.setImage("assets/image/"+theme.getBackgroundImage().toString()+".gif");
        }
        revalidate();
        repaint();
    }
}