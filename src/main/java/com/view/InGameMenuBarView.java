package com.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import com.GameEngine.GameState;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;

public class InGameMenuBarView extends JPanel implements Observable {
	private Level level;
	private JLabel timeLabel;
	private JButton home;
	private JButton settings;
	private final List<Observer> observers = new ArrayList<>();

	public InGameMenuBarView(Level level) {
		this.level = level;
		this.setLayout(new BorderLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setBackground(Color.WHITE);

		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		ImageIcon settings = new ImageIcon("assets/image/in-game-buttons/settings.png");

		this.home = new JButton(resizedIcon(homeIcon));
		this.home.setPreferredSize(new Dimension(60, 60));
		this.home.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		this.settings = new JButton(resizedIcon(settings));
		this.timeLabel = new JLabel("Temps écoulé : 0:00");

		this.add(this.home, BorderLayout.WEST);
		this.add(this.timeLabel, BorderLayout.CENTER);
		this.add(this.settings, BorderLayout.EAST);
	}

	public JButton getHome() {
		return this.home;
	}

	public JButton getSettings() {
		return this.settings;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}

	@Override
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);
	    if (this.level != null) {
	        this.timeLabel.setText("Temps : " + level.getFormattedElapsedTime());
	    }
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}
