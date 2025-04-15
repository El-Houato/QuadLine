package com.view;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import com.GameEngine.GameState;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;

public class InGameMenuBarView extends JPanel implements Observable {
	private Level level;
	private JLabel timeLabel;
	private JButton homeButton;
	private JButton settingsButton;
	private JButton infoButton;
	private final List<Observer> observers = new ArrayList<>();

	public InGameMenuBarView(Level level) {
		this.level = level;

		// Configuration de la barre de menu
		this.setLayout(new FlowLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setOpaque(false); // Fond transparent pour permettre un dégradé

		// Bouton "Home"
		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		this.homeButton = createStyledButton(resizedIcon(homeIcon));
		this.homeButton.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		// Bouton Information
		ImageIcon infIcon = new ImageIcon("assets/image/in-game-buttons/info.png");
		this.infoButton = createStyledButton(infIcon);
		this.infoButton.addActionListener(e -> notifyObservers(this, GameState.INFORMATION_STATE, "CHANGE_GAMESTATE"));

		// Bouton "Settings"
		ImageIcon settingsIcon = new ImageIcon("assets/image/in-game-buttons/settings.png");
		this.settingsButton = createStyledButton(resizedIcon(settingsIcon));
		this.settingsButton.addActionListener(e -> notifyObservers(this, GameState.SETTINGS_STATE, "CHANGE_GAMESTATE"));

		// Label pour le temps écoulé
		this.timeLabel = new JLabel("Temps écoulé : 0:00", JLabel.CENTER);
		this.timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
		this.timeLabel.setForeground(Color.WHITE);

		// Ajout des composants
		add(this.homeButton);
		add(this.timeLabel);
		add(this.settingsButton);
		this.add(this.infoButton);
	}

	private JButton createStyledButton(ImageIcon icon) {
		JButton button = new JButton();
		button.setPreferredSize(new Dimension(60, 60));
		button.setBackground(new Color(50, 50, 50));
		button.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
		button.setFocusPainted(false);
		button.setOpaque(true);

		// Redimensionner l'icône pour qu'elle s'adapte à la taille du bouton
		ImageIcon resizedIcon = new ImageIcon(icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
		button.setIcon(resizedIcon);

		// Effet de survol
		button.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseEntered(java.awt.event.MouseEvent evt) {
				button.setBackground(new Color(70, 130, 180));
			}

			@Override
			public void mouseExited(java.awt.event.MouseEvent evt) {
				button.setBackground(new Color(50, 50, 50));
			}
		});

		return button;
	}

	private ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		return new ImageIcon(imageRedim);
	}

	public void updateTimeLabel() {
		this.timeLabel.setText("Temps écoulé : " + this.level.getFormattedElapsedTime());
		this.timeLabel.revalidate();
		repaint();
	}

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