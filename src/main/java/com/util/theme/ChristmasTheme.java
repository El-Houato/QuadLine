package com.util.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * The {@code ChristmasTheme} class implements the {@link Theme} interface
 * and provides a festive Christmas-themed style and assets for the user
 * interface.
 * <p>
 * It features traditional Christmas colors, decorative fonts, and themed button
 * icons
 * to create a cheerful holiday atmosphere in the application.
 * </p>
 */
public class ChristmasTheme implements Theme {

    /**
     * Returns the name of the theme.
     *
     * @return the string "Christmas"
     */
    @Override
    public String getThemeName() {
        return "Christmas";
    }

    /**
     * Returns the general background image for the Christmas theme.
     *
     * @return the {@link Image} used as the background
     */
    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/ChristmasBackground.png");
    }

    /**
     * Returns the file path for the home screen background image.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getHomeBackgroundImage() {
        return "assets/image/ChristmasHomeBackground.gif";
    }

    /**
     * Returns the color used for title text.
     *
     * @return a crimson red {@link Color}
     */
    @Override
    public Color getTitleColor() {
        return new Color(220, 20, 60);
    }

    /**
     * Returns the font used for titles.
     *
     * @return a bold {@link Font} in Comic Sans MS typeface and size 40
     */
    @Override
    public Font getTitleFont() {
        return new Font("Comic Sans MS", Font.BOLD, 40);
    }

    /**
     * Returns the icon used for the "previous" navigation button.
     *
     * @return a scaled {@link Icon} of the left arrow image
     */
    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/christmasLeft.png")
                .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the icon used for the "next" navigation button.
     *
     * @return a scaled {@link Icon} of the right arrow image
     */
    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/christmasRight.png")
                .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the background color of buttons.
     *
     * @return a dark forest green {@link Color}
     */
    @Override
    public Color getButtonColor() {
        return new Color(0, 100, 0);
    }

    /**
     * Returns the color used for button text.
     *
     * @return a gold {@link Color}
     */
    @Override
    public Color getButtonTextColor() {
        return new Color(255, 215, 0);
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
     * Returns the starting color of the button gradient.
     *
     * @return a dark red {@link Color}
     */
    @Override
    public Color getButtonGradientStart() {
        return new Color(200, 0, 0);
    }

    /**
     * Returns the ending color of the button gradient.
     *
     * @return a reddish-orange {@link Color}
     */
    @Override
    public Color getButtonGradientEnd() {
        return new Color(255, 69, 0);
    }

    /**
     * Returns the starting color of the hover effect gradient on buttons.
     *
     * @return a light red {@link Color}
     */
    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 160, 122);
    }

    /**
     * Returns the ending color of the hover effect gradient on buttons.
     *
     * @return a soft beige {@link Color}
     */
    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 218, 185);
    }

    /**
     * Returns the file path of the navigation bar background image.
     *
     * @return the file path as a {@link String}
     */
    @Override
    public String getNavbarBackgroundPath() {
        return "assets/image/ChristmasnavBar.png";
    }
}
