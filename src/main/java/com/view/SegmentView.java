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

    public SegmentView(Segment segment, SegmentPosition position, int cellSize){
        this.segment = segment;
        this.position = position; 
        this.setOpaque(false) ;
        setSegmentBounds(cellSize);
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
        g2d.setStroke(new BasicStroke(segment.isHeavy() ? 6 : 3));
        g2d.setColor(getColorForType(segment.getType()));

        int w = getWidth();
        int h = getHeight();

        int padding = 10;

        switch (position) {
            case RIGHT:
                g2d.drawLine(w / 2, h-padding, w / 2, padding);
                break;
            case LEFT:
                g2d.drawLine(w / 2, padding, w / 2, h-padding);
                break;
            case UP:
                g2d.drawLine(padding, h / 2, w-padding, h / 2);
                break;
            case DOWN:
                g2d.drawLine(padding, h / 2, w-padding, h / 2);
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

    public void setSegmentBounds(int cellSize) {
        int segmentSize = cellSize / 3;
        int offset = (cellSize - segmentSize) / 2;
    
        switch (position) {
            case UP:
                this.setBounds(offset, 0, segmentSize, segmentSize);
                break;
            case DOWN:
                this.setBounds(offset, cellSize - segmentSize, segmentSize, segmentSize);
                break;
            case LEFT:
                this.setBounds(0, offset, segmentSize, segmentSize);
                break;
            case RIGHT:
                this.setBounds(cellSize - segmentSize, offset, segmentSize, segmentSize);
                break;
        }
    }    
    
}