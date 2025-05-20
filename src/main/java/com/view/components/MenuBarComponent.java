package com.view.components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.GameEngine.GameState;

import com.util.Observable;
import com.util.Observer;

/**
 * <h1>MenuBarComponent</h1>
 * <p>
 * The <b>MenuBarComponent</b> class is a custom Swing component that provides a
 * menu bar
 * for in-game navigation and actions. It includes buttons for home, settings,
 * information,
 * and hints, and notifies observers when these actions are triggered.
 * </p>
 *
 * <h2>Features:</h2>
 * <ul>
 * <li>Stylized buttons for home, settings, info, and hint actions.</li>
 * <li>Custom gradient background for a modern UI look.</li>
 * <li>Observer pattern support for notifying listeners of user actions.</li>
 * </ul>
 *
 * <h2>Usage:</h2>
 * <p>
 * Instantiate and add to your main game view. Register observers to react to
 * button actions.
 * </p>
 *
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class MenuBarComponent extends JPanel implements Observable {

	// private JLabel timeLabel;

	private JButton homeButton;
	private JButton settingsButton;
	private JButton infoButton;
	private JButton hintButton;
	private final List<Observer> observers = new ArrayList<>();

	/**
	 * Constructs a MenuBarComponent with stylized buttons and layout.
	 */
	public MenuBarComponent() {

		this.setLayout(new FlowLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setOpaque(true);
		this.setBackground(new Color(20, 20, 40));

		// "Home" button
		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		this.homeButton = createStyledButton(homeIcon);
		this.homeButton.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		// "Info" button
		ImageIcon infIcon = new ImageIcon("assets/image/in-game-buttons/info.png");
		this.infoButton = createStyledButton(infIcon);
		this.infoButton.addActionListener(e -> notifyObservers(this, GameState.INFORMATION_STATE, "CHANGE_GAMESTATE"));

		// "Hint" button
		ImageIcon hintIcon = new ImageIcon("assets/image/in-game-buttons/hint.png");
		this.hintButton = createStyledButton(hintIcon);
		this.hintButton.addActionListener(e -> notifyObservers(this, null, "HINT"));

		// "Settings" button
		ImageIcon settingsIcon = new ImageIcon("assets/image/in-game-buttons/settings.png");
		this.settingsButton = createStyledButton(settingsIcon);
		this.settingsButton.addActionListener(e -> notifyObservers(this, GameState.SETTINGS_STATE, "CHANGE_GAMESTATE"));

		// // Uncomment to add a time label later
		// this.timeLabel = new JLabel("Elapsed time: 0:00", JLabel.CENTER);
		// this.timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
		// this.timeLabel.setForeground(Color.WHITE);
		// add(this.timeLabel);

		// Add components
		add(this.homeButton);
		add(this.settingsButton);
		add(this.infoButton);
		add(this.hintButton);
	}

	/**
	 * Creates a stylized button with a custom icon and appearance.
	 *
	 * @param originalIcon The icon to display on the button.
	 * @return A stylized JButton.
	 */
	private JButton createStyledButton(ImageIcon originalIcon) {
		final int BUTTON_SIZE = 64;
		final int ICON_SIZE = 56;

		// Resize the icon
		Image scaledImage = originalIcon.getImage().getScaledInstance(ICON_SIZE, ICON_SIZE, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);

		// Create the button with custom painting
		JButton button = new JButton(scaledIcon) {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2d = (Graphics2D) g.create();
				g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2d.setColor(new Color(50, 50, 50, 200));
				g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
				g2d.dispose();
				super.paintComponent(g);
			}
		};

		button.setPreferredSize(new Dimension(BUTTON_SIZE, BUTTON_SIZE));
		button.setContentAreaFilled(false);
		button.setBorderPainted(false);
		button.setFocusPainted(false);
		button.setOpaque(false);
		button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Hand cursor

		return button;
	}

	// Uncomment to enable time label update later
	// public void updateTimeLabel() {
	// this.timeLabel.setText("Elapsed time: " +
	// this.level.getFormattedElapsedTime());
	// this.timeLabel.revalidate();
	// repaint();
	// }

	/**
	 * Paints the gradient background of the menu bar.
	 *
	 * @param g The Graphics context.
	 */
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		// Draw a gradient background
		Graphics2D g2d = (Graphics2D) g.create();
		int width = getWidth();
		int height = getHeight();
		Color color1 = new Color(20, 20, 40);
		Color color2 = new Color(0, 0, 0);
		g2d.setPaint(new GradientPaint(0, 0, color1, 0, height, color2));
		g2d.fillRect(0, 0, width, height);
		g2d.dispose();
	}

	/**
	 * Returns the home button.
	 *
	 * @return The home JButton.
	 */
	public JButton getHomeButton() {
		return this.homeButton;
	}

	/**
	 * Returns the settings button.
	 *
	 * @return The settings JButton.
	 */
	public JButton getSettingsButton() {
		return this.settingsButton;
	}

	/**
	 * Returns the list of observers registered to this component.
	 *
	 * @return The list of observers.
	 */
	@Override
	public List<Observer> getObservers() {
		return observers;
	}

}