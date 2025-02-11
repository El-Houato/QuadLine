package com.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();

    static {
        images.put("INERT", new ImageIcon("assets/inert.png"));
        images.put("ROTATION", new ImageIcon("assets/inert.png"));
        images.put("TRANSLATION", new ImageIcon("assets/translation.png"));
    }

    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
