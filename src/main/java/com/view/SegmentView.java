package com.view;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import javax.swing.*;

import java.awt.*;

public class SegmentView extends JPanel{
    private Segment segment;
    private SegmentPosition position ;

    public enum SegmentPosition {
        UP, DOWN, LEFT, RIGHT
    }

    public SegmentView(Segment segment, SegmentPosition position){
        this.segment = segment;
        this.position = position; 
        this.setOpaque(false) ;
        this.setPreferredSize(new Dimension(80, 80));
        this.setSize(new Dimension(80,80));
        System.out.println("SegmentView Created");
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        System.out.println("RENTRE DANS PAINTCOMPONENTS");
        if (segment == null) {
            System.out.println("[DEBUG] : This segment is null");
            return;
        }
        System.out.println("[DEBUG] : This segment is not null, drawing segment ...");
        Graphics2D g2d = (Graphics2D) g; 
        g2d.setStroke(new BasicStroke(segment.isHeavy() ? 4 : 2));
        g2d.setColor(getColorForType(segment.getType()));

        int w = getWidth();
        int h = getHeight();
        int midX = w / 2;
        int midY = h / 2;

        switch (position) {
            case UP:
                g2d.drawLine(midX, 0, midX, h / 4);
                break;
            case DOWN:
                g2d.drawLine(midX, h, midX, h * 3 / 4);
                break;
            case LEFT:
                g2d.drawLine(0, midY, w / 4, midY);
                break;
            case RIGHT:
                g2d.drawLine(w, midY, w * 3 / 4, midY);
                break;
        }
    }

    private Color getColorForType(SegmentType type) {
        switch (type) {
            case ONE: return Color.RED;
            case TWO: return Color.BLUE;
            case THREE: return Color.GREEN;
            default: return Color.BLACK;
        }
    }

    public void setSegment(Segment segment){
        this.segment = segment;
        repaint();
    }
}