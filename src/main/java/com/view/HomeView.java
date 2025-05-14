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
import com.view.ui.LoadingScreen;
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

        String backgroundPath = "assets/image/DefaultHomeBackground.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

        // Création et affichage de l'écran de chargement
        LoadingScreen loadingScreen = new LoadingScreen();
        gifPanel.add(loadingScreen, BorderLayout.CENTER);
        loadingScreen.setMessage("Loading...");

        // Chargement asynchrone
        new SwingWorker<Void, Integer>() {
            @Override
            protected Void doInBackground() throws Exception {
                // Étape 1: Préparation (10%)
                publish(10);
                Thread.sleep(500); // Simule une étape longue

                // Étape 2: Chargement du niveau (30%)
                publish(30);
                level = LevelManager.loadLevel(0); // Charge le niveau

                // Étape 3: Initialisation de l'affichage (20%)
                publish(50);
                Thread.sleep(500); // Simule une étape longue

                // Étape 4: Configuration des observateurs (10%)
                publish(70);
                Thread.sleep(500); // Simule une étape longue

                // Étape 5: Finalisation (30%)
                publish(100);
                level.addObserver((observable, o, event) -> {
                    if (level.getGraph().isLevelSolved()) {
                        notifyObservers(HomeView.this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE");
                        if (gifPanel != null) {
                            gifPanel.removeAll(); // removes all the children
                            if (gifPanel instanceof GifPanel) {
                                ((GifPanel) gifPanel).disposeGif(); // dispose of the gif
                            }
                            Container parent = gifPanel.getParent();
                            if (parent != null)
                                parent.remove(gifPanel);
                            gifPanel = null;
                        }

                        // free the level
                        level = null;
                    }
                });

                return null;
            }

            @Override
            protected void process(List<Integer> chunks) {
                // Met à jour la progression avec la dernière valeur
                int progress = chunks.get(chunks.size() - 1);
                loadingScreen.setProgress(progress);
            }

            @Override
            protected void done() {
                try {
                    get(); // Vérifie les erreurs
                    gifPanel.remove(loadingScreen); // Retire l'écran de chargement

                    // Ajout du panneau central après le chargement
                    JPanel centerPanel = createCenterPanel();
                    gifPanel.add(centerPanel, BorderLayout.CENTER);

                    revalidate();
                    repaint();
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(
                            null,
                            "Erreur de chargement du niveau : " + e.getMessage(),
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();

        add(gifPanel);
    }

    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                Tile tile = level.getTile(0, 0);
                if (tile == null)
                    return;

                int tileSize = 150;
                int coordX = gifPanel.getWidth() / 2 - tileSize / 2;
                int coordY = gifPanel.getHeight() / 2 - tileSize / 2;

                g2d.setColor(Color.WHITE);
                TileComponent.paintComponent(
                        g2d,
                        coordX,
                        coordY,
                        tileSize,
                        tile);

                QuadLineNode[] edges = tile.getEdges();
                ArrayList<QuadLineNode> visited = new ArrayList<>();
                for (int k = 0; k < edges.length; k++) {
                    QuadLineNode node = edges[k];
                    if (node == null || visited.contains(node))
                        continue;
                    visited.add(node);

                    if (node instanceof QuadLineGarageNode) {
                        QuadLineGarageNode garageNode = (QuadLineGarageNode) node;
                        GarageComponent.paintComponent(
                                g2d,
                                k,
                                coordX,
                                coordY,
                                garageNode,
                                150,
                                ((QuadLineGarageNode) garageNode).getSegmentTypeAccepted());
                    }

                    if (node.getCurrentContent() instanceof Segment) {
                        g2d.setColor(Color.WHITE);
                        Segment segment = node.getCurrentContent();
                        SegmentComponent.paintComponent(
                                g2d,
                                k,
                                coordX,
                                coordY,
                                node,
                                tileSize,
                                segment);
                    }
                }
            }
        };

        centerPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Point clickCoords = e.getPoint();

                final int x = (int) (clickCoords.getX() - gifPanel.getWidth() / 2 - 75) / 75;
                final int y = (int) (clickCoords.getY() - gifPanel.getHeight() / 2 - 75) / 75;

                if (x < -1 || x > 0 || y < -1 || y > 1)
                    return;

                level.execute(0, 0);

                HomeView.this.revalidate();
                HomeView.this.repaint();
            }
        });

        centerPanel.setPreferredSize(new Dimension(
                gifPanel.getWidth(),
                gifPanel.getHeight()));

        centerPanel.setOpaque(false);

        return centerPanel;
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    @Override
    public void onThemeChanged(Theme theme) {
        if (gifPanel != null) {
            gifPanel.setImage(theme.getHomeBackgroundImage());
        }
        revalidate();
        repaint();
    }
}