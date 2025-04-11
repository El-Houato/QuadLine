package com.util.theme;

import java.awt.*;
import javax.swing.*;

public interface Theme {

    // Image de fond (ex: pour ImagePanel)
    Image getBackgroundImage();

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

    
}
