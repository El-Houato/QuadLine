package com.util.theme;

import java.awt.Color;
import java.awt.Font;

import com.util.sound.SoundManager.MusicScene;

public interface Theme {
    Color getBackgroundColor();
    Color getTileColor();
    Color getSegmentColor();
    Font getFont();
    String getBackgroundGifPath();
    MusicScene getThemeMusic();
}
