package com.view;

import java.util.ArrayList;
import java.util.List;

import java.awt.*;
import javax.swing.*;
import com.util.Observable;
import com.util.Observer;
import com.view.components.CustomScrollBarUI;

public class InformationView extends JPanel implements Observable {

        private final List<Observer> observers = new ArrayList<>();

        private JPanel northPanel;
        private JPanel mainPanel;

        private JTabbedPane tabbedPane;

        private JScrollPane tilesTab;
        private JScrollPane segmentsTab;
        private JScrollPane garagesTab;

        private JPanel tilesPanel;
        private JPanel segmentsPanel;
        private JPanel garagesPanel;

        public InformationView() {
                setLayout(new BorderLayout());

                instanciateAllComponents();

                add(mainPanel, BorderLayout.CENTER);
                add(northPanel, BorderLayout.NORTH);
                fillTabs();
        }

        private void instanciateAllComponents() {
                this.northPanel = new JPanel();
                this.mainPanel = new JPanel(new BorderLayout());

                this.tabbedPane = new JTabbedPane();

                this.tilesTab = new JScrollPane();
                this.tilesTab.getVerticalScrollBar().setUI(new CustomScrollBarUI());
                this.tilesTab.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                this.tilesTab.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

                this.segmentsTab = new JScrollPane();
                this.segmentsTab.getVerticalScrollBar().setUI(new CustomScrollBarUI());
                this.segmentsTab.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                this.segmentsTab.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

                this.garagesTab = new JScrollPane();
                this.garagesTab.getVerticalScrollBar().setUI(new CustomScrollBarUI());
                this.garagesTab.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                this.garagesTab.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

                this.tilesPanel = new JPanel();
                this.tilesPanel.setLayout(new BoxLayout(tilesPanel, BoxLayout.Y_AXIS));

                this.segmentsPanel = new JPanel();
                this.segmentsPanel.setLayout(new BoxLayout(segmentsPanel, BoxLayout.Y_AXIS));

                this.garagesPanel = new JPanel();
                this.garagesPanel.setLayout(new BoxLayout(garagesPanel, BoxLayout.Y_AXIS));

                this.tilesTab.add(tilesPanel);
                this.segmentsTab.add(segmentsPanel);
                this.garagesTab.add(garagesPanel);

                this.northPanel.add(new JButton("close"));
                this.mainPanel.add(tabbedPane, BorderLayout.CENTER);
        }

        private void fillTabs() {

                fillTilesPanelContent();

                this.tilesTab.setViewportView(tilesPanel);
                this.segmentsTab.setViewportView(segmentsPanel);
                this.garagesTab.setViewportView(garagesPanel);

                this.tabbedPane.addTab("Tiles", tilesTab);
                this.tabbedPane.addTab("Segments", segmentsTab);
                this.tabbedPane.addTab("Garages", garagesTab);
                this.tabbedPane.setPreferredSize(new Dimension(800, 600));
                this.tabbedPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                this.tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));
                this.tabbedPane.setBackground(Color.LIGHT_GRAY);
                this.tabbedPane.setForeground(Color.BLACK);
                this.tabbedPane.setOpaque(true);
                this.tabbedPane.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                this.tabbedPane.setFocusable(true);

        }

        private void fillTilesPanelContent() {
                tilesPanel.add(createRow(
                                "assets/image/tiles/ROTATION.png",
                                "Rotation Tile",
                                "This tile rotates when activated, changing the direction of anything "
                                                + "that interacts with it."));
                tilesPanel.add(createRow(
                                "assets/image/tiles/RIGHT.png",
                                "Strong Tile",
                                "A powerful tile that pushes everything in its path in a specific direction. "
                                                + "If an object stands in the way, it will be moved along with the force."));

                tilesPanel.add(createRow(
                                "assets/image/tiles/UP.png",
                                "Weak Tile",
                                "Similar to the StrongTile, but with a gentler effect. "
                                                + "It pushes objects in a specific direction but does not move items "
                                                + "that are positioned directly to its sides."));

                tilesPanel.add(createRow(
                                "assets/image/tiles/LINKED_ROTATION.png",
                                "Linked Rotation Tile",
                                "A special type of tile that is connected to another tile. "
                                                + "When one of them is activated, the linked tile automatically rotates as well, "
                                                + "creating a synchronized movement effect."));

                tilesPanel.add(createRow(
                                "assets/image/tiles/Chameleon.png",
                                "Chameleon",
                                "A shape-shifting tile that takes on the properties of the RotationTile, "
                                                +
                                                "StrongTile, or WeakTile depending on how it's used. Each interaction changes "
                                                + "its behavior, making it unpredictable and versatile."));
                tilesPanel.add(createRow(
                                "assets/image/tiles/ROTATION.png",
                                "Rotation Tile",
                                "This tile rotates when activated, changing the direction of anything "
                                                + "that interacts with it."));
                tilesPanel.add(createRow(
                                "assets/image/tiles/RIGHT.png",
                                "Strong Tile",
                                "A powerful tile that pushes everything in its path in a specific direction. "
                                                + "If an object stands in the way, it will be moved along with the force."));

                tilesPanel.add(createRow(
                                "assets/image/tiles/UP.png",
                                "Weak Tile",
                                "Similar to the StrongTile, but with a gentler effect. "
                                                + "It pushes objects in a specific direction but does not move items "
                                                + "that are positioned directly to its sides."));

                tilesPanel.add(createRow(
                                "assets/image/tiles/LINKED_ROTATION.png",
                                "Linked Rotation Tile",
                                "A special type of tile that is connected to another tile. "
                                                + "When one of them is activated, the linked tile automatically rotates as well, "
                                                + "creating a synchronized movement effect."));

                tilesPanel.add(createRow(
                                "assets/image/tiles/Chameleon.png",
                                "Chameleon",
                                "A shape-shifting tile that takes on the properties of the RotationTile, "
                                                +
                                                "StrongTile, or WeakTile depending on how it's used. Each interaction changes "
                                                + "its behavior, making it unpredictable and versatile."));

        }

        // TODO: Trouver des images pour les segments et les garages
        private JPanel createRow(String imagePath, String name, String description) {
                JPanel row = new JPanel(new GridBagLayout()) {
                        @Override
                        protected void paintComponent(Graphics g) {
                                super.paintComponent(g);
                                Graphics2D g2 = (Graphics2D) g;
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                                g2.setColor(new Color(245, 245, 245));
                                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                        }
                };
                row.setOpaque(false);
                row.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

                GridBagConstraints gbc = new GridBagConstraints();
                gbc.insets = new Insets(5, 10, 5, 10);
                gbc.gridy = 0;
                gbc.anchor = GridBagConstraints.CENTER;

                // === IMAGE ===
                ImageIcon icon = new ImageIcon(imagePath);
                icon = new ImageIcon(icon.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH));
                JLabel objImage = new JLabel(icon);
                objImage.setPreferredSize(new Dimension(64, 64));
                objImage.setOpaque(true);
                objImage.setBackground(Color.WHITE);
                objImage.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

                gbc.gridx = 0;
                gbc.weightx = 0;
                gbc.fill = GridBagConstraints.NONE;
                row.add(objImage, gbc);

                // === NAME (multi-ligne avec JTextArea) ===
                JTextArea objName = new JTextArea(name);
                objName.setFont(new Font("Segoe UI", Font.BOLD, 16));
                objName.setLineWrap(true);
                objName.setWrapStyleWord(true);
                objName.setEditable(false);
                objName.setOpaque(false);
                objName.setForeground(new Color(33, 33, 33));
                objName.setBorder(null);
                objName.setPreferredSize(new Dimension(150, 40));

                gbc.gridx = 1;
                gbc.weightx = 0;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                row.add(objName, gbc);

                // === DESCRIPTION ===
                JTextArea objDescription = new JTextArea(description);
                objDescription.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                objDescription.setLineWrap(true);
                objDescription.setWrapStyleWord(true);
                objDescription.setEditable(false);
                objDescription.setOpaque(false);
                objDescription.setForeground(new Color(60, 60, 60));
                objDescription.setBorder(null);

                gbc.gridx = 2;
                gbc.weightx = 1.0;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                row.add(objDescription, gbc);

                return row;
        }

        @Override
        public List<Observer> getObservers() {
                return observers;
        }

}
