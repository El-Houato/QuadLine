package com.ui;

import javax.swing.*;

public class TileButton extends JButton {
    private int i, j;
    private String segmentType;

    public TileButton(int i, int j, String segmentType) {
        this.i = i;
        this.j = j;
        this.segmentType = segmentType;
        this.setIcon(getSegmentIcon(segmentType));
    }

    private ImageIcon getSegmentIcon(String segmentType) {
        String path = "/image/" + segmentType + ".jpg"; // Image correspondant au segment
        java.net.URL imgURL = getClass().getResource(path);
        if (imgURL == null) {
            System.err.println("Image non trouvée : " + path);
            return null;
        }
        return new ImageIcon(imgURL);
    }

    public int getI() { return i; }
    public int getJ() { return j; }
}
