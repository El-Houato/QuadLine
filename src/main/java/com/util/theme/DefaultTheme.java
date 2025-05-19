package com.util.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * The {@code DefaultTheme} class implements the {@link Theme} interface
 * and provides default styling and assets for a user interface.
 * <p>
 * This theme offers neutral design elements such as basic colors,
 * fonts, and standard icons, suitable as a fallback or base UI theme.
 * </p>
 */
public class DefaultTheme implements Theme {

    /**
     * Returns the name of the theme.
     *
     * @return the string "Default"
     */
    @Override
    public String getThemeName() {
        return "Default";
    }

    /**
     * Returns the general background image.
     *
     * @return the {@link Image} used as the background
     */
    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/DefaultBackground.png");
    }

    /**
     * Returns the file path for the home screen background image.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getHomeBackgroundImage() {
        return "assets/image/DefaultHomeBackground.gif";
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
     * @return a bold {@link Font} in Arial typeface and size 32
     */
    @Override
    public Font getTitleFont() {
        return new Font("Arial", Font.BOLD, 32);
    }

    /**
     * Returns the icon used for the "previous" navigation button.
     *
     * @return a scaled {@link Icon} of the left arrow image
     */
    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/leftArrow.png")
            .getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the icon used for the "next" navigation button.
     *
     * @return a scaled {@link Icon} of the right arrow image
     */
    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/rightArrow.png")
            .getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the background color of buttons.
     *
     * @return a dark gray {@link Color}
     */
    @Override
    public Color getButtonColor() {
        return new Color(50, 50, 50);
    }

    /**
     * Returns the color used for button text.
     *
     * @return the {@link Color} white
     */
    @Override
    public Color getButtonTextColor() {
        return Color.WHITE;
    }

    /**
     * Returns the font used for buttons.
     *
     * @return a plain {@link Font} in Arial typeface and size 18
     */
    @Override
    public Font getButtonFont() {
        return new Font("Arial", Font.PLAIN, 18);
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
     * Returns the starting color of the button gradient.
     *
     * @return an orange {@link Color}
     */
    @Override
    public Color getButtonGradientStart() {
        return new Color(255, 140, 0);
    }

    /**
     * Returns the ending color of the button gradient.
     *
     * @return an orange-red {@link Color}
     */
    @Override
    public Color getButtonGradientEnd() {
        return new Color(255, 69, 0);
    }

    /**
     * Returns the starting color of the hover effect gradient on buttons.
     *
     * @return a lighter orange {@link Color}
     */
    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 160, 50);
    }

    /**
     * Returns the ending color of the hover effect gradient on buttons.
     *
     * @return a lighter red-orange {@link Color}
     */
    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 89, 50);
    }

    /**
     * Returns the file path of the navigation bar background.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getNavbarBackgroundPath() {
        return "assets/image/DefaultnavBar.png";
    }
}
