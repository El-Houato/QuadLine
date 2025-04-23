package com.view.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();
    private static final String path = "assets/image/tiles/";
    static {
        images.put("INERT", new ImageIcon("assets/tiles/inert.png"));
        images.put("ROTATION", new ImageIcon(path + "ROTATION.png"));
        images.put("WEAK-TRANSLATION-UP", new ImageIcon("assets/image/tiles/UP.png"));
        images.put("WEAK-TRANSLATION-DOWN", new ImageIcon(path + "DOWN.png"));
        images.put("WEAK-TRANSLATION-LEFT", new ImageIcon(path + "LEFT.png"));
        images.put("WEAK-TRANSLATION-RIGHT", new ImageIcon(path + "RIGHT.png"));
        images.put("STRONG-TRANSLATION-UP", new ImageIcon(path + "STRONG_UP.png"));
        images.put("STRONG-TRANSLATION-DOWN", new ImageIcon(path + "STRONG_DOWN.png"));
        images.put("STRONG-TRANSLATION-LEFT", new ImageIcon(path + "STRONG_LEFT.png"));
        images.put("STRONG-TRANSLATION-RIGHT", new ImageIcon(path + "STRONG_RIGHT.png"));
        images.put("TRIANGLE", new ImageIcon(path + "TRIANGLE.png"));
        images.put("HEXAGON", new ImageIcon(path + "HEX.png"));
        images.put("LINKED_ROTATION", new ImageIcon(path + "LINKED_ROTATION.png"));
    }
    
    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
