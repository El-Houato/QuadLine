package com.util.theme;

import java.awt.*;
import javax.swing.*;

public class ChristmasTheme implements Theme {

    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/blackCubeBackground.jpg");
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
}
