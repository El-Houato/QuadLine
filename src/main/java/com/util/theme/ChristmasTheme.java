package com.util.theme;

import java.awt.Color;
import java.awt.Font;

import com.util.sound.SoundManager.MusicScene;

public class ChristmasTheme implements Theme {

    @Override
    public Color getBackgroundColor() {
        return new Color(0, 102, 51); // Vert sapin
    }

    @Override
    public Color getTileColor() {
        return new Color(204, 0, 0); // Rouge Noël
    }

    @Override
    public Color getSegmentColor(){
        return new Color(255, 255, 255); // Blanc neige
    }

    @Override
    public Font getFont() {
        return new Font("Georgia", Font.BOLD, 16); 
    }

    @Override
    public String getBackgroundGifPath() {
        return "assets/backgrounds/winter_wonderland.gif";
        // A utiliser : https://app.lottiefiles.com/premium-assets/packs/featured/christmas-2916
    }

    @Override
    public MusicScene getThemeMusic() {
        return MusicScene.CHRISTMAS;
    }
}
