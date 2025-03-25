package com.core.graph;

import com.util.graph.*;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

public class QuadLineTeleportationNode extends QuadLineNode {
	private QuadLineTeleportationNode pairedNode;
	private boolean isAnimating = false;
	private static final long ANIMATION_DELAY = 500;
    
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
			this.isAnimating = true;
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

	@Override
    public void update() {
        if (this.isAnimating()) {
            try {
                Thread.sleep(ANIMATION_DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            this.setAnimating(false);
        }
        super.update();
    }
}