package com.view;

import javax.swing.JMenuBar;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.MediaTracker;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.GameEngine.GameState;
import com.util.Observable;
import com.core.Level;

public class MenuBarView extends JPanel implements Observable{
	private Level level;
	private JButton home;
	private JButton textItem;
	private JButton settings;

	public MenuBarView (Level level) {
		this.setLayout(new BorderLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setBackground(Color.WHITE);
		this.level = level;
    
		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		ImageIcon settings = new ImageIcon("assets/image/in-game-buttons/settings.png");

		this.home = new JButton(resizedIcon(homeIcon));
		this.home.setPreferredSize(new Dimension(60, 60));
		this.home.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		this.textItem = new JButton(this.informations());
		this.textItem.setBorder(new EmptyBorder(10, 10, 10, 10));
		this.textItem.setEnabled(false);

		this.settings = new JButton(resizedIcon(settings));
		this.home.setPreferredSize(new Dimension(60, 60));

		this.add(this.home, BorderLayout.WEST);
		this.add(this.textItem, BorderLayout.CENTER);
		this.add(this.settings, BorderLayout.EAST);
	}

	public JButton getHome() {
		return this.home;
	}
	public JButton getSettings() {
		return this.settings;
	}
	public Level getLevel() {
		return this.level;
	}

	public String informations(){
		String res = "GameState";
		// //on récupère le gameState
		// switch(GameState){
		// 	case CHAPTER_1: res = "CHAPTER 1";
		// 	//etc
		// }
		return res;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}
}
