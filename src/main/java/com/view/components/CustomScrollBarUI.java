package com.view.components;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

public class CustomScrollBarUI extends BasicScrollBarUI {

    // Define colors for thumb and track
    private final Color thumbColorStart = new Color(44, 130, 201); // Light blue
    private final Color thumbColorEnd = new Color(22, 75, 124); // Dark blue
    private final Color trackColor = new Color(240, 240, 240); // Light gray track

    @Override
    protected JButton createDecreaseButton(int orientation) {
        return createHiddenButton();
    }

    @Override
    protected JButton createIncreaseButton(int orientation) {
        return createHiddenButton();
    }

    private JButton createHiddenButton() {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(0, 0)); // Hide the button
        button.setOpaque(false);
        button.setBorderPainted(false);
        return button;
    }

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

    @Override
    protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(trackColor);
        g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);

        g2.dispose();
    }
}
