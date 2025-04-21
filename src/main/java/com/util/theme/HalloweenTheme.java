package com.util.theme;

import java.awt.*;
import javax.swing.*;

public class HalloweenTheme implements Theme {

    @Override
    public String getThemeName(){
        return "Halloween";
    }

    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/HalloweenBackground.png");
    }

    @Override
    public String getHomeBackgroundImage(){
        return "assets/image/HalloweenHomeBackground.gif";
    }

    @Override
    public Color getTitleColor() {
        return new Color(255, 140, 0); // Orange citrouille
    }

    @Override
    public Font getTitleFont() {
        return new Font("Creepster", Font.BOLD, 42); // Si la police est dispo, sinon fallback sur Serif
    }

    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/halloweenLeft.png")
            .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/halloweenRight.png")
            .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    @Override
    public Color getButtonColor() {
        return new Color(48, 25, 52); // Violet sombre
    }

    @Override
    public Color getButtonTextColor() {
        return new Color(255, 255, 255); // Blanc fantomatique
    }

    @Override
    public Font getButtonFont() {
        return new Font("Verdana", Font.BOLD, 20);
    }
    // TODO : ajouter les images specifique a chaque theme
    @Override
    public String getHomeButtonIconPath() {
        return "assets/image/buttons/HomeButton.svg";
    }

    @Override
    public String getStoryButtonIconPath() {
        return "assets/image/buttons/StoryButton.svg";
    }

    @Override
    public String getChallengeButtonIconPath() {
        return "assets/image/buttons/TrialButton.svg";
    }

    @Override
    public String getSurvivalButtonIconPath() {
        return "assets/image/buttons/RushButton.svg";
    }

    @Override
    public String getSettingsButtonIconPath() {
        return "assets/image/buttons/SettingsButton.svg";
    }

    @Override
    public Color getButtonGradientStart() {
        return new Color(80, 0, 0); // Rouge sang
    }

    @Override
    public Color getButtonGradientEnd() {
        return new Color(153, 50, 204); // Violet sorcier
    }

    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 165, 0); // Orange vif
    }

    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 69, 0); // Rouge effrayant
    }

    @Override 
    public String getNavbarBackgroundPath(){
        return "assets/image/HalloweennavBar.png";
    }
}
