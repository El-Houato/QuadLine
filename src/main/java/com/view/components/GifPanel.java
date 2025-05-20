package com.view.components;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 * <h1>GifPanel</h1>
 * <p>
 * The <b>GifPanel</b> class is a custom JPanel that allows displaying a GIF or
 * an image
 * as the background of the panel. The background is automatically resized to
 * fit
 * the dimensions of the panel.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Supports displaying GIFs or static images as the background.</li>
 * <li>Automatically resizes the background to fit the panel's dimensions.</li>
 * <li>Provides a method to dynamically update the background image or GIF.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * GifPanel gifPanel = new GifPanel("path/to/your/gif.gif");
 * JFrame frame = new JFrame();
 * frame.add(gifPanel);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class GifPanel extends JPanel {
    private ImageIcon backgroundGif;

    /**
     * Constructs a new <b>GifPanel</b> with the specified GIF or image as the
     * background.
     * 
     * @param gifPath The path to the GIF or image file to be used as the
     *                background.
     * @throws RuntimeException If the GIF or image cannot be loaded.
     */
    public GifPanel(String gifPath) {
        try {
            backgroundGif = new ImageIcon(gifPath);
        } catch (Exception e) {
            throw new RuntimeException("Erreur de chargement du gif " + e);
        }
    }

    /**
     * Paints the component by drawing the background GIF or image, resized to fit
     * the panel.
     * 
     * @param g The <code>Graphics</code> object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundGif == null)
            return;
        g.drawImage(backgroundGif.getImage(), 0, 0, getWidth(), getHeight(), this);
    }

    /**
     * Updates the background image or GIF of the panel.
     * 
     * @param backgroundPath The path to the new GIF or image file to be used as the
     *                       background.
     */
    public void setImage(String backgroundPath) {
        backgroundGif = new ImageIcon(backgroundPath);

        Image img = backgroundGif.getImage();
        MediaTracker tracker = new MediaTracker(this);
        tracker.addImage(img, 0);
        try {
            tracker.waitForID(0);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        repaint();
    }

    /**
     * Returns the current background image or GIF of the panel.
     * 
     * @return The current background image or GIF.
     */
    public void disposeGif() {
        if (backgroundGif != null) {
            backgroundGif.getImage().flush();
            backgroundGif = null;
        }
    }
}