package com.view;

import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.view.components.CustomScrollBarUI;

/**
 * <h1>InformationView</h1>
 * <p>
 * The <b>InformationView</b> class is a custom JPanel that displays detailed
 * information about tiles, segments, and garages in a tabbed interface. It
 * provides a visually enhanced UI with custom styles and dynamic resizing.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Tabbed interface for organizing information.</li>
 * <li>Custom styling for panels, tabs, and scrollbars.</li>
 * <li>Dynamic resizing of content based on the panel's dimensions.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * InformationView infoView = new InformationView();
 * JFrame frame = new JFrame();
 * frame.add(infoView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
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

        /**
         * Constructs a new <b>InformationView</b> and initializes its components.
         * Adds a listener to dynamically adjust row widths when resized.
         */
        public InformationView() {
                setLayout(new BorderLayout());
                instanciateAllComponents();

                add(mainPanel, BorderLayout.CENTER);
                add(northPanel, BorderLayout.NORTH);
                fillTabs();

                this.addComponentListener(new java.awt.event.ComponentAdapter() {
                        @Override
                        public void componentResized(java.awt.event.ComponentEvent e) {
                                adjustRowWidths();
                        }
                });
        }

        /**
         * Dynamically adjusts the widths of rows in the tiles panel based on the
         * available width.
         */
        private void adjustRowWidths() {
                int availableWidth = this.getWidth() - 100;
                for (Component component : tilesPanel.getComponents()) {
                        if (component instanceof JPanel) {
                                JPanel row = (JPanel) component;
                                for (Component rowComponent : row.getComponents()) {
                                        if (rowComponent instanceof JTextArea) {
                                                JTextArea textArea = (JTextArea) rowComponent;
                                                if (textArea.getText().length() > 0) {
                                                        int preferredWidth = availableWidth / 3;
                                                        int preferredHeight = calculateTextAreaHeight(textArea,
                                                                        preferredWidth);
                                                        textArea.setPreferredSize(
                                                                        new Dimension(preferredWidth, preferredHeight));
                                                }
                                        }
                                }
                        }
                }
                tilesPanel.revalidate();
                tilesPanel.repaint();
        }

        /**
         * Calculates the height of a JTextArea based on its content and a given width.
         * 
         * @param textArea The JTextArea whose height needs to be calculated.
         * @param width    The width to fit the text within.
         * @return The calculated height of the JTextArea.
         */
        private int calculateTextAreaHeight(JTextArea textArea, int width) {
                FontMetrics metrics = textArea.getFontMetrics(textArea.getFont());
                String text = textArea.getText();
                if (text == null || text.isEmpty()) {
                        return metrics.getHeight();
                }

                int lines = 0;
                for (String paragraph : text.split("\n")) {
                        int lineWidth = 0;
                        int lastSpace = -1;
                        int start = 0;
                        for (int i = 0; i < paragraph.length(); i++) {
                                char c = paragraph.charAt(i);
                                if (c == ' ') lastSpace = i;
                                lineWidth += metrics.charWidth(c);
                                if (lineWidth > width) {
                                        lines++;
                                        if (lastSpace >= start) {
                                                i = lastSpace;
                                        }
                                        start = i + 1;
                                        lineWidth = 0;
                                }
                        }
                        lines++;
                }
                return lines * metrics.getHeight();
        }

        /**
         * Instantiates and styles all components of the InformationView.
         * Includes custom styles for panels, tabbed panes, and scrollbars.
         */
        private void instanciateAllComponents() {
                // =========================
                // North Panel
                // =========================
                this.northPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)) {
                        @Override
                        protected void paintComponent(Graphics g) {
                                super.paintComponent(g);
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                                // Dark Blue Gradient effect
                                GradientPaint gp = new GradientPaint(
                                                0, 0, new Color(70, 70, 90),
                                                0, getHeight(), new Color(50, 50, 70));
                                g2.setPaint(gp);
                                g2.fillRect(0, 0, getWidth(), getHeight());

                                g2.setColor(new Color(100, 100, 120));
                                g2.fillRect(0, getHeight() - 3, getWidth(), 3);

                                // A little shadow effect
                                g2.setColor(new Color(0, 0, 0, 50));
                                g2.fillRect(0, getHeight(), getWidth(), 5);

                                g2.dispose();
                        }
                };
                northPanel.setPreferredSize(new Dimension(800, 50));
                northPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

                // =========================
                // Main Panel
                // =========================
                this.mainPanel = new JPanel(new BorderLayout()) {
                        @Override
                        protected void paintComponent(Graphics g) {
                                super.paintComponent(g);
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                                int arc = 20;
                                GradientPaint gp = new GradientPaint(
                                                0, 0, new Color(60, 60, 80),
                                                0, getHeight(), new Color(40, 40, 60));
                                g2.setPaint(gp);
                                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);

                                g2.setColor(new Color(100, 100, 120));
                                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);

                                g2.setColor(new Color(255, 255, 255, 20));
                                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, arc, arc);

                                g2.dispose();
                        }
                };
                mainPanel.setOpaque(false);
                mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

                // =========================
                // Custom JTabbedPane
                // =========================
                this.tabbedPane = new JTabbedPane();
                this.tabbedPane.setUI(new BasicTabbedPaneUI() {
                        private final Color selectedTabColorStart = new Color(80, 120, 200);
                        private final Color selectedTabColorEnd = new Color(40, 60, 120);
                        private final Color unselectedTabColorStart = new Color(90, 90, 90);
                        private final Color unselectedTabColorEnd = new Color(70, 70, 70);

                        @Override
                        protected void installDefaults() {
                                super.installDefaults();
                                tabAreaInsets.left = 10;
                                tabInsets = new Insets(5, 20, 5, 20);
                        }

                        @Override
                        protected void paintTabBackground(Graphics g, int tabPlacement, int tabIndex,
                                        int x, int y, int w, int h, boolean isSelected) {
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                                Color startColor = isSelected ? selectedTabColorStart : unselectedTabColorStart;
                                Color endColor = isSelected ? selectedTabColorEnd : unselectedTabColorEnd;

                                GradientPaint gp = new GradientPaint(x, y, startColor, x, y + h, endColor);
                                g2.setPaint(gp);

                                int arc = 15;
                                g2.fillRoundRect(x, y, w, h, arc, arc);

                                g2.dispose();
                        }

                        @Override
                        protected void paintTabBorder(Graphics g, int tabPlacement, int tabIndex,
                                        int x, int y, int w, int h, boolean isSelected) {
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                                int arc = 15;
                                g2.setColor(isSelected ? Color.WHITE : Color.GRAY);
                                g2.drawRoundRect(x, y, w, h, arc, arc);

                                g2.dispose();
                        }

                        @Override
                        protected void paintContentBorder(Graphics g, int tabPlacement, int selectedIndex) {

                        }
                });

                // =========================
                // ScrollPanes & Custom UI
                // =========================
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

                // =========================
                // Panels for the tabs
                // =========================
                this.tilesPanel = new JPanel();
                this.tilesPanel.setLayout(new BoxLayout(tilesPanel, BoxLayout.Y_AXIS));
                this.tilesPanel.setOpaque(false);

                this.segmentsPanel = new JPanel();
                this.segmentsPanel.setLayout(new BoxLayout(segmentsPanel, BoxLayout.Y_AXIS));
                this.segmentsPanel.setOpaque(false);

                this.garagesPanel = new JPanel();
                this.garagesPanel.setLayout(new BoxLayout(garagesPanel, BoxLayout.Y_AXIS));
                this.garagesPanel.setOpaque(false);

                this.tilesTab.setViewportView(tilesPanel);
                this.segmentsTab.setViewportView(segmentsPanel);
                this.garagesTab.setViewportView(garagesPanel);

                // Close Button with more style
                JButton closeButton = new JButton("Close");
                closeButton.setPreferredSize(new Dimension(100, 35));
                closeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
                closeButton.setForeground(Color.WHITE);
                closeButton.setBackground(new Color(80, 120, 200));
                closeButton.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(60, 90, 150), 2),
                                BorderFactory.createEmptyBorder(5, 15, 5, 15)));
                closeButton.setFocusPainted(false);
                closeButton.addMouseListener(new MouseAdapter() {
                        public void mouseEntered(MouseEvent evt) {
                                closeButton.setBackground(new Color(100, 140, 220));
                        }

                        public void mouseExited(MouseEvent evt) {
                                closeButton.setBackground(new Color(80, 120, 200));
                        }
                });
                closeButton.addActionListener(e -> notifyObservers(this, GameState.IN_GAME, "CHANGE_GAMESTATE"));

                this.northPanel.add(closeButton);
                this.mainPanel.add(tabbedPane, BorderLayout.CENTER);
        }

        /**
         * Fills the tabs with content for tiles, segments, and garages.
         */
        private void fillTabs() {
                fillTilesPanelContent();
                fillSegmentsPanelContent();
                fillGaragesPanelContent();

                this.tabbedPane.addTab("Tiles", tilesTab);
                this.tabbedPane.addTab("Segments", segmentsTab);
                this.tabbedPane.addTab("Garages", garagesTab);

                this.tabbedPane.setPreferredSize(new Dimension(800, 600));
                this.tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));
                this.tabbedPane.setForeground(Color.WHITE);
                this.tabbedPane.setOpaque(false);
        }

        /**
         * Fills the garages tab with content.
         */
        private void fillGaragesPanelContent() {
                this.garagesPanel.add(createRow(
                                "assets/image/garages/basicGarage.png",
                                "Basic Garage",
                                "A fixed location where Segments must be placed. Nothing happens when a Segment enters a Garage, but the level is only completed once all Segments are stored in Garages."));

                this.garagesPanel.add(createRow(
                                "assets/image/garages/lockedGarage.png",
                                "Locked Garage",
                                "A special Garage that remains closed until a KeySegment is used. Once unlocked, it behaves like a regular Garage and can store a Segment. The level cannot be completed unless all LockedGarages are unlocked."));
        }

        /**
         * Fills the segments tab with content.
         */
        private void fillSegmentsPanelContent() {
                this.segmentsPanel.add(createRow(
                                "assets/image/segments/basicSegment.png",
                                "Basic Segment",
                                "A movable bar that must be guided into a Garage to complete the puzzle. It slides across the grid and relies entirely on the surrounding Tiles to change its path and reach the correct destination."));

                this.segmentsPanel.add(createRow(
                                "assets/image/segments/keySegment.png",
                                "Key Segment",
                                "A special key used to unlock a LockedGarage. Once the key is used, it disappears from play, preventing repeated access."));
        }

        /**
         * Fills the tiles tab with content.
         */
        private void fillTilesPanelContent() {
                this.tilesPanel.add(createRow(
                                "assets/image/tiles/ROTATION_DIRECT.png",
                                "Rotation Tile",
                                "This tile rotates when activated, changing the direction of anything that interacts with it."));

                this.tilesPanel.add(createRow(
                                "assets/image/tiles/STRONG_RIGHT.png",
                                "Strong Tile",
                                "A powerful tile that pushes everything in its path in a specific direction. If an object stands in the way, it will be moved along with the force."));

                this.tilesPanel.add(createRow(
                                "assets/image/tiles/RIGHT.png",
                                "Weak Tile",
                                "Similar to the StrongTile, but with a gentler effect. It pushes objects in a specific direction but does not move items that are positioned directly to its sides."));

                this.tilesPanel.add(createRow(
                                "assets/image/tiles/LINKED_ROTATION.png",
                                "Linked Rotation Tile",
                                "A special type of tile that is connected to another tile. When one of them is activated, the linked tile automatically rotates as well, creating a synchronized movement effect."));

                this.tilesPanel.add(createRow(
                                "assets/image/tiles/Chameleon.png",
                                "Chameleon",
                                "A shape-shifting tile that takes on the properties of the RotationTile, StrongTile, or WeakTile depending on how it's used. Each interaction changes its behavior, making it unpredictable and versatile."));

                this.tilesPanel.add(createRow(
                                "assets/image/tiles/FragileTile.png",
                                "Fragile Tile",
                                "A tile that can be any type of tile but has the particularity of having only a limited number of use(s). When the tile has reached its limit, it becomes unusable. \n \n The color guide: \n \n Magenta = 7 uses left \n Blue = 6 uses left \n  Cyan = 5 uses left \n  Green = 4 uses left \n Yellow = 3 uses left \n Orange = 2 uses left \n Red = 1 use left"));

        }

        /**
         * Creates a row with an image, name, and description for display in a tab.
         * 
         * @param imagePath   The path to the image to display.
         * @param name        The name of the item.
         * @param description The description of the item.
         * @return A JPanel representing the row.
         */
        private JPanel createRow(String imagePath, String name, String description) {
                JPanel row = new JPanel(new GridBagLayout()) {
                        @Override
                        protected void paintComponent(Graphics g) {
                                super.paintComponent(g);
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                                int width = getWidth();
                                int height = getHeight();

                                GradientPaint gp = new GradientPaint(
                                                0, 0, new Color(245, 245, 245),
                                                0, height, new Color(220, 220, 220));
                                g2.setPaint(gp);
                                g2.fillRoundRect(0, 0, width, height, 20, 20);

                                g2.setColor(new Color(180, 180, 180, 70));
                                g2.drawRoundRect(1, 1, width - 2, height - 2, 20, 20);

                                g2.dispose();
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

                // === NAME ===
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

        /**
         * Returns the list of observers registered to this observable object.
         * 
         * @return A list of observers.
         */
        @Override
        public List<Observer> getObservers() {
                return observers;
        }
}