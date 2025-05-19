package com.util.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.Icon;

public interface Theme {
    // Nom du theme
    String getThemeName();

    // Image de fond 
    Image getBackgroundImage();
    String getHomeBackgroundImage();

    // Titre
    Color getTitleColor();
    Font getTitleFont();

    // Boutons navigation (flèches gauche/droite)
    Icon getPrevButtonIcon();
    Icon getNextButtonIcon();

    // Boutons de niveaux
    Color getButtonColor();
    Color getButtonTextColor();
    Font getButtonFont();
    Color getButtonGradientStart();
    Color getButtonGradientEnd();
    Color getButtonHoverGradientStart();
    Color getButtonHoverGradientEnd();


    // Navigation button 
    String getHomeButtonIconPath();
    String getStoryButtonIconPath();
    String getChallengeButtonIconPath();
    String getSurvivalButtonIconPath();
    String getSettingsButtonIconPath();

    String getNavbarBackgroundPath();
}
