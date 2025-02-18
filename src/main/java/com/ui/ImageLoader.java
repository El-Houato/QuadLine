package com.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();

    static {
        images.put("INERT", new ImageIcon("assets/inert.png"));
        images.put("ROTATION", new ImageIcon("assets/image/UP.jpg"));
        images.put("TRANSLATION-UP", new ImageIcon("assets/image/UP.jpg"));
        images.put("TRANSLATION-DOWN", new ImageIcon("assets/image/DOWN.jpg"));
        images.put("TRANSLATION-LEFT", new ImageIcon("assets/image/LEFT.jpg"));
        images.put("TRANSLATION-RIGHT", new ImageIcon("assets/image/RIGHT.jpg"));
    }
    
    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
