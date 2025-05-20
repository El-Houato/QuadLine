package com.view.ui;


import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;

/**
 * Utility class for loading and caching image icons used in the UI.
 * 
 * <p>Images are loaded statically at class initialization and stored
 * in a map keyed by string identifiers representing the image type.
 * This allows efficient reuse of ImageIcon instances without
 * reloading from disk multiple times.</p>
 * 
 * <p>Images correspond to different tile types and their states,
 * such as rotations, translations, shapes (triangle, hex), and linked rotations.</p>
 * 
 * Usage example:
 * <pre>
 * ImageIcon icon = ImageLoader.getImage("ROTATION-DIRECT");
 * </pre>
 */
public class ImageLoader {
    private static final Map<String, ImageIcon> images = new HashMap<>();
    @SuppressWarnings("unused")
    private static final String path = "assets/image/tiles/";

    // Static initializer loads images once at class loading time
    static {
        images.put("INERT", new ImageIcon("assets/tiles/inert.png"));
        images.put("ROTATION-DIRECT", new ImageIcon("assets/image/tiles/ROTATION_DIRECT.png"));
        images.put("ROTATION-INDIRECT", new ImageIcon("assets/image/tiles/ROTATION_INDIRECT.png"));
        images.put("WEAK-TRANSLATION-UP", new ImageIcon("assets/image/tiles/UP.png"));
        images.put("WEAK-TRANSLATION-DOWN", new ImageIcon("assets/image/tiles/DOWN.png"));
        images.put("WEAK-TRANSLATION-LEFT", new ImageIcon("assets/image/tiles/LEFT.png"));
        images.put("WEAK-TRANSLATION-RIGHT", new ImageIcon("assets/image/tiles/RIGHT.png"));
        images.put("STRONG-TRANSLATION-UP", new ImageIcon("assets/image/tiles/STRONG_UP.png"));
        images.put("STRONG-TRANSLATION-DOWN", new ImageIcon("assets/image/tiles/STRONG_DOWN.png"));
        images.put("STRONG-TRANSLATION-LEFT", new ImageIcon("assets/image/tiles/STRONG_LEFT.png"));
        images.put("STRONG-TRANSLATION-RIGHT", new ImageIcon("assets/image/tiles/STRONG_RIGHT.png"));
        images.put("TRIANGLE", new ImageIcon("assets/image/tiles/TRIANGLE.png"));
        images.put("HEX", new ImageIcon("assets/image/tiles/HEX.png"));
        images.put("LINKED_ROTATION", new ImageIcon("assets/image/tiles/LINKED_ROTATION.png"));
    }

    /**
     * Returns the ImageIcon associated with the given type.
     * 
     * @param type the key string representing the image type
     * @return the ImageIcon if found, or {@code null} if no image corresponds to the type
     */
    public static ImageIcon getImage(String type) {
        return images.getOrDefault(type, null);
    }
}
