package com.view;

import java.util.ArrayList;
import java.util.List;

import java.awt.*;
import javax.swing.*;
import com.util.Observable;
import com.util.Observer;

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
                this.segmentsTab = new JScrollPane();
                this.garagesTab = new JScrollPane();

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

                /*
                 * tilesPanel.add(createRow(
                 * "assets/image/tiles/Chameleon.png",
                 * "Chameleon",
                 * "A shape-shifting tile that takes on the properties of the RotationTile, "
                 * +
                 * "StrongTile, or WeakTile depending on how it’s used. Each interaction changes "
                 * + "its behavior, making it unpredictable and versatile."
                 * ));
                 */
        }

        // TODO: Trouver des images pour les segments et les garages
        private void segmentsPanelContent() {
                segmentsPanel.add(createRow(
                                "assets/image/segments/UP.png",
                                "Up Segment",
                                "A segment that moves objects upwards when activated. "
                                                + "It can be used to create vertical paths or to lift objects to higher levels."));

                segmentsPanel.add(createRow(
                                "assets/image/segments/DOWN.png",
                                "Down Segment",
                                "A segment that moves objects downwards when activated. "
                                                + "It can be used to create vertical paths or to lower objects to lower levels."));

                segmentsPanel.add(createRow(
                                "assets/image/segments/LEFT.png",
                                "Left Segment",
                                "A segment that moves objects to the left when activated. "
                                                + "It can be used to create horizontal paths or to push objects to the left."));

                segmentsPanel.add(createRow(
                                "assets/image/segments/RIGHT.png",
                                "Right Segment",
                                "A segment that moves objects to the right when activated. "
                                                + "It can be used to create horizontal paths or to push objects to the right."));
        }

        private JPanel createRow(String imagePath, String name, String description) {
                JPanel row = new JPanel(new FlowLayout());

                ImageIcon icon = new ImageIcon(imagePath);
                icon = new ImageIcon(icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
                JLabel objImage = new JLabel(icon);
                objImage.setPreferredSize(new Dimension(50, 50));
                objImage.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
                objImage.setHorizontalAlignment(SwingConstants.CENTER);
                objImage.setVerticalAlignment(SwingConstants.CENTER);
                objImage.setPreferredSize(new Dimension(50, 50));
                objImage.setMaximumSize(new Dimension(50, 50));
                objImage.setMinimumSize(new Dimension(50, 50));
                objImage.setSize(new Dimension(50, 50));
                objImage.setOpaque(true);
                objImage.setBackground(Color.WHITE);
                objImage.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

                JLabel objName = new JLabel(name);
                objName.setFont(new Font("Arial", Font.BOLD, 14));
                objName.setPreferredSize(new Dimension(100, 50));
                objName.setMaximumSize(new Dimension(100, 50));
                objName.setMinimumSize(new Dimension(100, 50));
                objName.setSize(new Dimension(100, 50));
                objName.setOpaque(true);
                objName.setBackground(Color.WHITE);
                objName.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                objName.setHorizontalAlignment(SwingConstants.CENTER);
                objName.setVerticalAlignment(SwingConstants.CENTER);
                objName.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

                JLabel objDescription = new JLabel(description);
                objDescription.setFont(new Font("Arial", Font.PLAIN, 12));
                objDescription.setPreferredSize(new Dimension(200, 50));
                objDescription.setMaximumSize(new Dimension(200, 50));
                objDescription.setMinimumSize(new Dimension(200, 50));
                objDescription.setSize(new Dimension(200, 50));
                objDescription.setOpaque(true);
                objDescription.setBackground(Color.WHITE);
                objDescription.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                objDescription.setHorizontalAlignment(SwingConstants.CENTER);
                objDescription.setVerticalAlignment(SwingConstants.CENTER);
                objDescription.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

                row.add(objImage);
                row.add(objName);
                row.add(objDescription);

                return row;
        }

        @Override
        public List<Observer> getObservers() {
                return observers;
        }

}
