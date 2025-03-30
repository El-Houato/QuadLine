package com.view.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();

    static {
        images.put("INERT", new ImageIcon("assets/image/tiles/INERT.png"));
        images.put("ROTATION", new ImageIcon("assets/image/tiles/ROTATION.png"));
        images.put("TRANSLATION-UP", new ImageIcon("assets/image/tiles/UP.png"));
        images.put("TRANSLATION-DOWN", new ImageIcon("assets/image/tiles/DOWN.png"));
        images.put("TRANSLATION-LEFT", new ImageIcon("assets/image/tiles/LEFT.png"));
        images.put("TRANSLATION-RIGHT", new ImageIcon("assets/image/tiles/RIGHT.png"));
        images.put("LINKED_ROTATION", new ImageIcon("assets/image/tiles/LINKED_ROTATION.png"));
    }
    
    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
