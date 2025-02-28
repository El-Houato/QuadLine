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

        switch (position) {
            case UP:
                g2d.drawLine(w / 2, h, w / 2, 0);
                break;
            case DOWN:
                g2d.drawLine(w / 2, 0, w / 2, h);
                break;
            case LEFT:
                g2d.drawLine(w, h / 2, 0, h / 2);
                break;
            case RIGHT:
                g2d.drawLine(0, h / 2, w, h / 2);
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

    public void setSegmentBounds(int cellSize, SegmentPosition postion) {
        int segmentSize = cellSize / 3; 
        int offset = cellSize / 3;
        switch (position) {
            case UP:
                this.setBounds(offset, 0, segmentSize, segmentSize);
                break;
            case DOWN:
                this.setBounds(offset, 2 * offset, segmentSize, segmentSize);
                break;
            case LEFT:
                this.setBounds(0, offset, segmentSize, segmentSize);
                break;
            case RIGHT:
                this.setBounds(2 * offset, offset, segmentSize, segmentSize);
                break;
        }
    }
}