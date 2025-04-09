package com.util.theme;

import java.awt.Color;
import java.awt.Font;

import com.util.sound.SoundManager.MusicScene;

public class DefaultTheme implements Theme {

    @Override
    public Color getBackgroundColor() {
        return new Color(30, 30, 30);
    }

    @Override
    public Color getTileColor(){
        return new Color(60, 60, 60); 
    }

    @Override
    public Color getSegmentColor() {
        return Color.WHITE;
    }

    @Override
    public Font getFont() {
        return new Font("Arial", Font.PLAIN, 14);
    }

    @Override
    public String getBackgroundGifPath() {
        return "/assets/backgrounds/default.gif"; // à adapter à ton projet
    }

    @Override
    public MusicScene getThemeMusic() {
        return MusicScene.TITLE_SCREEN;
    }
}
