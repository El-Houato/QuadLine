package com.view.components;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicScrollBarUI;


/**
 * <h1>CustomScrollBarUI</h1>
 * <p>
 * The <b>CustomScrollBarUI</b> class provides a custom look and feel for
 * scrollbars.
 * It extends the <code>BasicScrollBarUI</code> class and customizes the
 * appearance
 * of the scrollbar thumb, track, and buttons.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Custom gradient thumb with rounded corners.</li>
 * <li>Light gray track for a clean and modern look.</li>
 * <li>Hidden increase and decrease buttons for a minimalist design.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * JScrollPane scrollPane = new JScrollPane();
 * scrollPane.getVerticalScrollBar().setUI(new CustomScrollBarUI());
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class CustomScrollBarUI extends BasicScrollBarUI {

    // Define colors for thumb and track
    private final Color thumbColorStart = new Color(44, 130, 201); // Light blue
    private final Color thumbColorEnd = new Color(22, 75, 124); // Dark blue
    private final Color trackColor = new Color(240, 240, 240); // Light gray track

    /**
     * Creates a hidden decrease button for the scrollbar.
     * 
     * @param orientation The orientation of the button.
     * @return A hidden button with no size or border.
     */
    @Override
    protected JButton createDecreaseButton(int orientation) {
        return createHiddenButton();
    }

    /**
     * Creates a hidden increase button for the scrollbar.
     * 
     * @param orientation The orientation of the button.
     * @return A hidden button with no size or border.
     */
    @Override
    protected JButton createIncreaseButton(int orientation) {
        return createHiddenButton();
    }

    /**
     * Creates a hidden button with no size or border.
     * 
     * @return A hidden button.
     */
    private JButton createHiddenButton() {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(0, 0)); // Hide the button
        button.setOpaque(false);
        button.setBorderPainted(false);
        return button;
    }

    /**
     * Paints the scrollbar thumb with a gradient and rounded corners.
     * 
     * @param g           The <code>Graphics</code> object used for painting.
     * @param c           The component on which the thumb is painted.
     * @param thumbBounds The bounds of the thumb.
     */
    @Override
    protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Create gradient for the thumb
        GradientPaint gradient = new GradientPaint(
                thumbBounds.x, thumbBounds.y, thumbColorStart,
                thumbBounds.x, thumbBounds.y + thumbBounds.height, thumbColorEnd);
        g2.setPaint(gradient);
        g2.fillRoundRect(thumbBounds.x, thumbBounds.y, thumbBounds.width, thumbBounds.height, 10, 10);

        g2.dispose();
    }

    /**
     * Paints the scrollbar track with a solid light gray color.
     * 
     * @param g           The <code>Graphics</code> object used for painting.
     * @param c           The component on which the track is painted.
     * @param trackBounds The bounds of the track.
     */
    @Override
    protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(trackColor);
        g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);

        g2.dispose();
    }
}