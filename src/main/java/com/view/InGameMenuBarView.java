package com.view;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

import com.GameEngine;
import com.GameEngine.GameState;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;

public class InGameMenuBarView extends JPanel implements Observable {

	private JLabel timeLabel;
	private JButton homeButton;
	private JButton settingsButton;
	private JButton infoButton;
	private JButton hintButton;
	private final List<Observer> observers = new ArrayList<>();

	private GameEngine gameEngine;
	private Level level;

	public InGameMenuBarView(GameEngine gameEngine) {
		// Configuration de la barre de menu
		this.gameEngine = gameEngine;
		this.level = gameEngine.getLevel();

		this.setLayout(new FlowLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setOpaque(false);

		// Bouton "Home"
		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		this.homeButton = createStyledButton(homeIcon);
		this.homeButton.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		// Bouton Information
		ImageIcon infIcon = new ImageIcon("assets/image/in-game-buttons/info.png");
		this.infoButton = createStyledButton(infIcon);
		this.infoButton.addActionListener(e -> notifyObservers(this, GameState.INFORMATION_STATE, "CHANGE_GAMESTATE"));

		// Bouton Information
		ImageIcon hintIcon = new ImageIcon("assets/image/in-game-buttons/hint.png");
		this.hintButton = createStyledButton(hintIcon);
		this.hintButton.addActionListener(e -> notifyObservers(this, null, "HINT"));

		// Bouton "Settings"
		ImageIcon settingsIcon = new ImageIcon("assets/image/in-game-buttons/settings.png");
		this.settingsButton = createStyledButton(settingsIcon);
		this.settingsButton.addActionListener(e -> notifyObservers(this, GameState.SETTINGS_STATE, "CHANGE_GAMESTATE"));

		// Label pour le temps écoulé
		this.timeLabel = new JLabel("Temps écoulé : 0:00", JLabel.CENTER);
		this.timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
		this.timeLabel.setForeground(Color.WHITE);

		// Ajout des composants
		add(this.homeButton);
		add(this.timeLabel);
		add(this.settingsButton);
		add(this.infoButton);
		add(this.hintButton);
	}

	private JButton createStyledButton(ImageIcon originalIcon) {
		// 1. Création du bouton avec des dimensions optimales
		JButton button = new JButton();
		final int BUTTON_SIZE = 64; // Correspond à la taille de vos images sources
		final int ICON_SIZE = 56; // Taille légèrement réduite pour la marge

		button.setPreferredSize(new Dimension(BUTTON_SIZE, BUTTON_SIZE));
		button.setMinimumSize(new Dimension(BUTTON_SIZE, BUTTON_SIZE));
		button.setMaximumSize(new Dimension(BUTTON_SIZE, BUTTON_SIZE));

		// 2. Configuration visuelle du bouton
		button.setBackground(new Color(50, 50, 50, 200)); // Arrière-plan semi-transparent
		button.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(70, 130, 180, 150), 2),
				BorderFactory.createEmptyBorder(4, 4, 4, 4) // Marge interne
		));
		button.setFocusPainted(false);
		button.setContentAreaFilled(true);
		button.setOpaque(true);

		// 3. Redimensionnement haute qualité de l'icône
		BufferedImage resizedIcon = new BufferedImage(ICON_SIZE, ICON_SIZE, BufferedImage.TYPE_INT_ARGB_PRE);
		Graphics2D g2d = resizedIcon.createGraphics();

		// Configuration du rendu haute qualité
		g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

		// Redimensionnement proportionnel
		Image originalImage = originalIcon.getImage();
		g2d.drawImage(originalImage, 0, 0, ICON_SIZE, ICON_SIZE, null);
		g2d.dispose();

		// 4. Application de l'icône avec surclassement pour le rendu
		button.setIcon(new ImageIcon(resizedIcon) {
			@Override
			public synchronized void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2d = (Graphics2D) g.create();
				g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
						RenderingHints.VALUE_INTERPOLATION_BICUBIC);
				g2d.drawImage(getImage(), x, y, getIconWidth(), getIconHeight(), null);
				g2d.dispose();
			}
		});

		return button;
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