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
        this.setOpaque(false) ;
        this.position = position; 
        this.setPreferredSize(new Dimension(80, 80));
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if (segment == null) {
            System.out.println("[DEBUG] : This segment is null");
            return;
        }
        System.out.println("[DEBUG] : This segment is not null, drawing segment ...");
        Graphics2D g2d = (Graphics2D) g; 
        g2d.setStroke(new BasicStroke(segment.isHeavy() ? 4 : 2));
        g2d.setColor(getColorForType(segment.getType()));

        switch (position) {
            case UP:
                g2d.drawLine(getWidth() / 2, 0, getWidth() / 2, getHeight() / 4);
                break;
            case DOWN:
                g2d.drawLine(getWidth() / 2, getHeight(), getWidth() / 2, getHeight() * 3 / 4);
                break;
            case LEFT:
                g2d.drawLine(0, getHeight() / 2, getWidth() / 4, getHeight() / 2);
                break;
            case RIGHT:
                g2d.drawLine(getWidth(), getHeight() / 2, getWidth() * 3 / 4, getHeight() / 2);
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