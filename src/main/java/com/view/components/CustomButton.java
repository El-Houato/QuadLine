package com.view.components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;

import com.util.ThemeObserver;
import com.util.theme.Theme;

public class CustomButton extends JButton implements ThemeObserver {

    private Color color1 = new Color(175, 115, 85);
    private Color color2 = new Color(110, 70, 50);

    private Color hoverColor1 = new Color(200, 140, 100);
    private Color hoverColor2 = new Color(130, 85, 60);

    private boolean hovered = false;

    public CustomButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Arial", Font.BOLD, 16));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setForeground(Color.LIGHT_GRAY);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setForeground(Color.WHITE);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint gp;
        if (hovered) {
            gp = new GradientPaint(0, 0, hoverColor1, 0, getHeight(), hoverColor2);
        } else {
            gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
        }
        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

        super.paintComponent(g);
        g2.dispose();
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.color1 = newTheme.getButtonGradientStart();
        this.color2 = newTheme.getButtonGradientEnd();
        this.hoverColor1 = newTheme.getButtonHoverGradientStart();
        this.hoverColor2 = newTheme.getButtonHoverGradientEnd();
        setForeground(newTheme.getButtonTextColor());
        setFont(newTheme.getButtonFont());
        repaint();
    }
}
