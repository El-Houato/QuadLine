package com.view.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();

    static {
        images.put("INERT", new ImageIcon("assets/inert.png"));
        images.put("ROTATION", new ImageIcon("assets/image/ROTATION.png"));
        images.put("TRANSLATION-UP", new ImageIcon("assets/image/UP.png"));
        images.put("TRANSLATION-DOWN", new ImageIcon("assets/image/DOWN.png"));
        images.put("TRANSLATION-LEFT", new ImageIcon("assets/image/LEFT.png"));
        images.put("TRANSLATION-RIGHT", new ImageIcon("assets/image/RIGHT.png"));
        images.put("LINKED_ROTATION", new ImageIcon("assets/image/LINKED_ROTATION.png"));
    }
    
    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
