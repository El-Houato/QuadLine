package com.util.theme;

import java.awt.*;
import javax.swing.*;

public class DefaultTheme implements Theme {

    @Override
    public String getThemeName(){
        return "Default";
    }

    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/DefaultBackground.png");
    }

    
    @Override
    public String getHomeBackgroundImage(){
        return "assets/image/DefaultHomeBackground.gif";
    }

    @Override
    public Color getTitleColor() {
        return Color.WHITE;
    }

    @Override
    public Font getTitleFont() {
        return new Font("Arial", Font.BOLD, 32);
    }

    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/leftArrow.png")
            .getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    }

    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/rightArrow.png")
            .getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    }

    @Override
    public Color getButtonColor() {
        return new Color(50, 50, 50);
    }

    @Override
    public Color getButtonTextColor() {
        return Color.WHITE;
    }

    @Override
    public Font getButtonFont() {
        return new Font("Arial", Font.PLAIN, 18);
    }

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
        return new Color(255, 140, 0);
    }
    
    @Override
    public Color getButtonGradientEnd() {
        return new Color(255, 69, 0);
    }
    
    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 160, 50);
    }
    
    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 89, 50);
    }

    @Override 
    public String getNavbarBackgroundPath(){
        return "assets/image/DefaultnavBar1.png";
    }
}
