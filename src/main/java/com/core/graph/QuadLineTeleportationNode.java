package com.core.graph;

import com.util.graph.*;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

public class QuadLineTeleportationNode extends QuadLineNode {
	private QuadLineTeleportationNode pairedNode;
	private boolean isAnimating = false;
    
    public QuadLineTeleportationNode(int i, int j) {
        super(i, j);
        this.pairedNode = null;
    }
    
    public void setPairedNode(QuadLineTeleportationNode node) {
        this.pairedNode = node;
    }
    
    public QuadLineTeleportationNode getPairedNode() {
        return pairedNode;
    }
    
    public void checkForTeleportation() {
        if (this.pairedNode != null && this.getCurrentContent() != null) {
            this.pairedNode.setNext(this.getCurrentContent());
            this.setNext(null);
        }
    }

	public boolean isAnimating() {
        return isAnimating;
    }
    
    public void setAnimating(boolean animating) {
        isAnimating = animating;
    }
}