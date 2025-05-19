package com.util.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * The {@code HalloweenTheme} class implements the {@link Theme} interface
 * and provides Halloween-themed resources such as background images, fonts,
 * colors, and icons for use in a graphical user interface.
 * <p>
 * This theme is intended to give a spooky and festive Halloween appearance
 * to applications through custom visuals and color schemes.
 * </p>
 */
public class HalloweenTheme implements Theme {

    /**
     * Returns the name of the theme.
     *
     * @return the string "Halloween"
     */
    @Override
    public String getThemeName() {
        return "Halloween";
    }

    /**
     * Returns the background image used in general screens.
     *
     * @return the background {@link Image} object
     */
    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/HalloweenBackground.png");
    }

    /**
     * Returns the file path of the animated background image for the home screen.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getHomeBackgroundImage() {
        return "assets/image/HalloweenHomeBackground.gif";
    }

    /**
     * Returns the color used for title text.
     *
     * @return the {@link Color} white
     */
    @Override
    public Color getTitleColor() {
        return Color.WHITE;
    }

    /**
     * Returns the font used for titles.
     *
     * @return a bold {@link Font} in Serif typeface and size 42
     */
    @Override
    public Font getTitleFont() {
        return new Font("Serif", Font.BOLD, 42);
    }

    /**
     * Returns the icon used for the "previous" navigation button.
     *
     * @return a scaled {@link Icon} of the Halloween left arrow image
     */
    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/halloweenLeft.png")
                .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the icon used for the "next" navigation button.
     *
     * @return a scaled {@link Icon} of the Halloween right arrow image
     */
    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/halloweenRight.png")
                .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the background color of buttons.
     *
     * @return a dark purple {@link Color}
     */
    @Override
    public Color getButtonColor() {
        return new Color(48, 25, 52);
    }

     /**
     * Returns the text color used on buttons.
     *
     * @return the {@link Color} white
     */
    @Override
    public Color getButtonTextColor() {
        return new Color(255, 255, 255);
    }

    /**
     * Returns the font used for buttons.
     *
     * @return a bold {@link Font} in Verdana typeface and size 20
     */
    @Override
    public Font getButtonFont() {
        return new Font("Verdana", Font.BOLD, 20);
    }

    /**
     * Returns the file path for the home button icon.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getHomeButtonIconPath() {
        return "assets/image/buttons/HomeButton.svg";
    }

    /**
     * Returns the file path for the story mode button icon.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getStoryButtonIconPath() {
        return "assets/image/buttons/StoryButton.svg";
    }

    /**
     * Returns the file path for the challenge mode button icon.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getChallengeButtonIconPath() {
        return "assets/image/buttons/TrialButton.svg";
    }

    /**
     * Returns the file path for the survival mode button icon.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getSurvivalButtonIconPath() {
        return "assets/image/buttons/RushButton.svg";
    }

    /**
     * Returns the file path for the settings button icon.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getSettingsButtonIconPath() {
        return "assets/image/buttons/SettingsButton.svg";
    }

    /**
     * Returns the start color of the button background gradient.
     *
     * @return a dark red {@link Color}
     */
    @Override
    public Color getButtonGradientStart() {
        return new Color(80, 0, 0);
    }

    /**
     * Returns the end color of the button background gradient.
     *
     * @return a medium purple {@link Color}
     */
    @Override
    public Color getButtonGradientEnd() {
        return new Color(153, 50, 204);
    }

    /**
     * Returns the start color for the hover gradient effect on buttons.
     *
     * @return an orange {@link Color}
     */
    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 165, 0);
    }

    /**
     * Returns the end color for the hover gradient effect on buttons.
     *
     * @return an orange-red {@link Color}
     */
    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 69, 0);
    }

    /**
     * Returns the file path for the navigation bar background.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getNavbarBackgroundPath() {
        return "assets/image/HalloweennavBar.png";
    }
}