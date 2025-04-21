package com.util.theme;

import java.awt.*;
import javax.swing.*;

public class ChristmasTheme implements Theme {

    @Override
    public String getThemeName(){
        return "Christmas";
    }

    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/ChristmasBackground.png");
    }

    @Override
    public String getHomeBackgroundImage(){
        return "assets/image/ChristmasHomeBackground.gif";
    }

    @Override
    public Color getTitleColor() {
        return new Color(220, 20, 60); 
    }

    @Override
    public Font getTitleFont() {
        return new Font("Comic Sans MS", Font.BOLD, 40);
    }

    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/christmasLeft.png")
            .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/christmasRight.png")
            .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    @Override
    public Color getButtonColor() {
        return new Color(0, 100, 0); // Vert sapin foncé
    }

    @Override
    public Color getButtonTextColor() {
        return new Color(255, 215, 0); // Or
    }

    @Override
    public Font getButtonFont() {
        return new Font("Verdana", Font.BOLD, 20); // Un peu plus épais et lisible
    }
    
    @Override
    public String getHomeButtonIconPath() {
        return "assets/image/buttons/oldHomeButton.svg";
    }

    @Override
    public String getStoryButtonIconPath() {
        return "assets/image/buttons/oldStoryButton.svg";
    }

    @Override
    public String getChallengeButtonIconPath() {
        return "assets/image/buttons/oldTrialButton.svg";
    }

    @Override
    public String getSurvivalButtonIconPath() {
        return "assets/image/buttons/oldRushButton.svg";
    }

    @Override
    public String getSettingsButtonIconPath() {
        return "assets/image/buttons/oldSettingsButton.svg";
    }

    @Override
    public Color getButtonGradientStart() {
        return new Color(200, 0, 0); // Rouge foncé
    }

    @Override
    public Color getButtonGradientEnd() {
        return new Color(255, 69, 0); // Orange rougeâtre
    }

    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 160, 122); // Rouge clair
    }

    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 218, 185); // Beige
    }

    @Override 
    public String getNavbarBackgroundPath(){
        return "assets/image/ChristmasnavBar.png";
    }
}
