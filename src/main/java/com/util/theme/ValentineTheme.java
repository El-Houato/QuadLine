package com.util.theme;

import java.awt.*;
import javax.swing.*;

public class ValentineTheme implements Theme {

    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/valentineBackground.jpg");
    }

    @Override
    public Color getTitleColor() {
        return new Color(255, 105, 180);
    }

    @Override
    public Font getTitleFont() {
        return new Font("Segoe Script", Font.BOLD, 38);
    }

    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/valentineLeft.png")
            .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/valentineRight.png")
            .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    @Override
    public Color getButtonColor() {
        return new Color(255, 182, 193);
    }

    @Override
    public Color getButtonTextColor() {
        return new Color(139, 0, 0);
    }

    @Override
    public Font getButtonFont() {
        return new Font("Verdana", Font.PLAIN, 20);
    }

    @Override
    public String getHomeButtonIconPath() {
        return "assets/image/buttons/ValentineHome.svg";
    }

    @Override
    public String getStoryButtonIconPath() {
        return "assets/image/buttons/ValentineStory.svg";
    }

    @Override
    public String getChallengeButtonIconPath() {
        return "assets/image/buttons/ValentineTrial.svg";
    }

    @Override
    public String getSurvivalButtonIconPath() {
        return "assets/image/buttons/ValentineRush.svg";
    }

    @Override
    public String getSettingsButtonIconPath() {
        return "assets/image/buttons/ValentineSettings.svg";
    }

    @Override
    public Color getButtonGradientStart() {
        return new Color(255, 105, 180);
    }

    @Override
    public Color getButtonGradientEnd() {
        return new Color(255, 182, 193);
    }

    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 240, 245);
    }

    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 192, 203);
    }
}
