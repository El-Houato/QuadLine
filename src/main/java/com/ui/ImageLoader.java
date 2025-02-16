package com.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();

    static {
        images.put("INERT", new ImageIcon("assets/inert.png"));
        images.put("ROTATION-DIRECT", new ImageIcon("assets/image/ROTATION-DIRECT.png"));
        images.put("ROTATION-INDIRECT", new ImageIcon("assets/ROTATION-INDIRECT.png"));
        images.put("TRANSLATION-UP", new ImageIcon("assets/image/UP.png"));
        images.put("TRANSLATION-DOWN", new ImageIcon("assets/image/DOWN.png"));
        images.put("TRANSLATION-LEFT", new ImageIcon("assets/image/LEFT.png"));
        images.put("TRANSLATION-RIGHT", new ImageIcon("assets/image/RIGHT.png"));
    }

    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
