package com.view;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import javax.swing.*;
import java.awt.*;

public class SegmentView extends JPanel{
    private Segment segment;

    public SegmentView(Segment segment){
        this.segment = segment;
        this.setOpaque(false) ;
        this.setPreferredSize(new Dimension(80, 80));
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if (segment == null) return;

        Graphics2D g2d = (Graphics2D) g; 
        g2d.setStroke(new BasicStroke(segment.isHeavy() ? 4 : 2));

        g2d.setColor(getColorForType(segment.getType()));
        g2d.drawLine(10, getHeight()/2, getWidth() - 10, getHeight()/2);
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