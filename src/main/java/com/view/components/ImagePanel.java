package com.view.components;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;

/**
 * <h1>ImagePanel</h1>
 * <p>
 * The <b>ImagePanel</b> class is a custom JPanel that allows displaying an
 * image
 * as the background of the panel. The image is automatically resized to fit
 * the dimensions of the panel.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Supports setting a background image.</li>
 * <li>Automatically resizes the image to fit the panel's dimensions.</li>
 * <li>Provides a method to update the background image dynamically.</li>
 * </ul>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class ImagePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private Image image = null;

    /**
     * Constructs an <b>ImagePanel</b> with the specified image as the background.
     * 
     * @param image The image to be used as the background.
     */
    public ImagePanel(Image image) {
        this.image = image;
    }

    /**
     * Paints the component by drawing the background image, resized to fit the
     * panel.
     * 
     * @param g The <code>Graphics</code> object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            // Draw the image resized to the panel's dimensions
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }

    /**
     * Updates the background image of the panel.
     * 
     * @param image The new image to be used as the background.
     */
    public void setBackgroundImage(Image image) {
        this.image = image;
    }
}