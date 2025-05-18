package com.view.components;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;

public class MenuBarComponent extends JPanel implements Observable {

	// private JLabel timeLabel;

	private JButton homeButton;
	private JButton settingsButton;
	private JButton infoButton;
	private JButton hintButton;
	private final List<Observer> observers = new ArrayList<>();

	public MenuBarComponent() {

		this.setLayout(new FlowLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setOpaque(true);
		this.setBackground(new Color(20, 20, 40));

		// Bouton "Home"
		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		this.homeButton = createStyledButton(homeIcon);
		this.homeButton.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		// Bouton Information
		ImageIcon infIcon = new ImageIcon("assets/image/in-game-buttons/info.png");
		this.infoButton = createStyledButton(infIcon);
		this.infoButton.addActionListener(e -> notifyObservers(this, GameState.INFORMATION_STATE, "CHANGE_GAMESTATE"));

		ImageIcon hintIcon = new ImageIcon("assets/image/in-game-buttons/hint.png");
		this.hintButton = createStyledButton(hintIcon);
		this.hintButton.addActionListener(e -> notifyObservers(this, null, "HINT"));

		// Bouton "Settings"
		ImageIcon settingsIcon = new ImageIcon("assets/image/in-game-buttons/settings.png");
		this.settingsButton = createStyledButton(settingsIcon);
		this.settingsButton.addActionListener(e -> notifyObservers(this, GameState.SETTINGS_STATE, "CHANGE_GAMESTATE"));

		// ! Label pour le temps écoulé

		// this.timeLabel = new JLabel("Temps écoulé : 0:00", JLabel.CENTER);
		// this.timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
		// this.timeLabel.setForeground(Color.WHITE);
		// add(this.timeLabel);

		// Ajout des composants
		add(this.homeButton);

		add(this.settingsButton);
		add(this.infoButton);
		add(this.hintButton);
	}

	private JButton createStyledButton(ImageIcon originalIcon) {
		final int BUTTON_SIZE = 64;
		final int ICON_SIZE = 56;

		// Redimensionnement de l'icône
		Image scaledImage = originalIcon.getImage().getScaledInstance(ICON_SIZE, ICON_SIZE, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);

		// Création du bouton avec peinture personnalisée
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
		button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Curseur main

		return button;
	}

	// ! CHECKER POUR LE REMETTRE PLUS TARD
	// public void updateTimeLabel() {
	// this.timeLabel.setText("Temps écoulé : " +
	// this.level.getFormattedElapsedTime());
	// this.timeLabel.revalidate();
	// repaint();
	// }

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		// Dessiner un fond dégradé
		Graphics2D g2d = (Graphics2D) g.create();
		int width = getWidth();
		int height = getHeight();
		Color color1 = new Color(20, 20, 40);
		Color color2 = new Color(0, 0, 0);
		g2d.setPaint(new GradientPaint(0, 0, color1, 0, height, color2));
		g2d.fillRect(0, 0, width, height);
		g2d.dispose();
	}

	public JButton getHomeButton() {
		return this.homeButton;
	}

	public JButton getSettingsButton() {
		return this.settingsButton;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

}