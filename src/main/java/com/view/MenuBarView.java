package com.view;

import javax.swing.JMenuBar;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.MediaTracker;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.GameEngine.GameState;
import com.util.Observable;
import com.core.Level;

public class MenuBarView extends JPanel implements Observable{
	private Level level;
	private JButton home;
	private JButton textItem;
	private JButton settings;

	public MenuBarView (Level level) {
		this.setPreferredSize(new Dimension(400, 70));
		this.level = level;
    
		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		ImageIcon settings = new ImageIcon("assets/image/in-game-buttons/settings.png");

		this.home = new JButton("Home",resizedIcon(homeIcon));
		home.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));

		this.textItem = new JButton(this.informations());
		textItem.setEnabled(false);

		this.settings = new JButton("Settings", resizedIcon(settings));

		this.add(this.home);
		this.add(this.settings);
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
		Image imageRedim = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}
}
