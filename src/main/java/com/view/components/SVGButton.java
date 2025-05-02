package com.view.components;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.io.File;
import java.net.URL;

import javax.swing.JButton;
import com.kitfox.svg.SVGDiagram;
import com.kitfox.svg.SVGException;
import com.kitfox.svg.SVGUniverse;

/**
 * <h1>SVGButton</h1>
 * <p>
 * The <b>SVGButton</b> class is a custom JButton that allows displaying an SVG
 * image as its content. The SVG is automatically scaled to fit the button's
 * dimensions while maintaining its aspect ratio.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Supports loading and rendering SVG files as button content.</li>
 * <li>Automatically scales the SVG to fit the button's dimensions.</li>
 * <li>Provides a method to dynamically update the SVG icon.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * SVGButton svgButton = new SVGButton("path/to/your/icon.svg");
 * svgButton.addActionListener(e -> System.out.println("Button clicked!"));
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class SVGButton extends JButton {
    private SVGDiagram svgDiagram;

    /**
     * Constructs a new <b>SVGButton</b> with the specified SVG file as its content.
     * 
     * @param svgPath The path to the SVG file to be displayed on the button.
     * @throws RuntimeException If the SVG file cannot be loaded.
     */
    public SVGButton(String svgPath) {
        super();
        setPreferredSize(new Dimension(84, 104)); // Default button size
        setBorderPainted(false); // Remove borders
        setContentAreaFilled(false); // Remove content fill
        setFocusPainted(false); // Remove focus outline
        setOpaque(false); // Make the button transparent
        loadSVG(svgPath);
    }

    /**
     * Loads the SVG file and prepares it for rendering.
     * 
     * @param svgPath The path to the SVG file.
     * @throws RuntimeException If the SVG file cannot be found or loaded.
     */
    private void loadSVG(String svgPath) {
        File svgFile = new File(svgPath);
        if (!svgFile.exists()) {
            throw new RuntimeException("SVG file not found: " + svgPath);
        }

        try {
            SVGUniverse svgUniverse = new SVGUniverse();
            URL svgURL = svgFile.toURI().toURL();
            svgDiagram = svgUniverse.getDiagram(svgUniverse.loadSVG(svgURL));
        } catch (Exception e) {
            throw new RuntimeException("Error loading SVG file: " + svgPath, e);
        }
    }

    /**
     * Paints the button by rendering the SVG image, scaled to fit the button's
     * dimensions.
     * 
     * @param g The <code>Graphics</code> object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (svgDiagram != null) {
            Graphics2D g2d = (Graphics2D) g.create();

            // Current button dimensions
            int buttonWidth = getWidth();
            int buttonHeight = getHeight();

            // Original SVG dimensions
            float svgWidth = svgDiagram.getWidth();
            float svgHeight = svgDiagram.getHeight();

            // Calculate scale factor while maintaining aspect ratio
            float scaleFactor = Math.min(buttonWidth / svgWidth, buttonHeight / svgHeight);

            // Center the SVG within the button
            float xOffset = (buttonWidth - svgWidth * scaleFactor) / 2;
            float yOffset = (buttonHeight - svgHeight * scaleFactor) / 2;

            // Apply transformations
            g2d.translate(xOffset, yOffset);
            g2d.scale(scaleFactor, scaleFactor);

            try {
                svgDiagram.render(g2d);
            } catch (SVGException e) {
                throw new RuntimeException("Error rendering SVG", e);
            }

            g2d.dispose();
        }
    }

    /**
     * Updates the SVG icon displayed on the button.
     * 
     * @param svgPath The path to the new SVG file.
     */
    public void setIcon(String svgPath) {
        loadSVG(svgPath);
        repaint();
    }
}