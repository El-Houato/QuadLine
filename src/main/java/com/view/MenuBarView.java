package com.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.GameEngine.GameState;
import com.SceneManager;
import com.util.Observable;
import com.util.Observer;

public class MenuBarView extends JPanel implements Observable {
	private SceneManager sceneManager;
	private JButton home;
	private JButton textItem;
	private JButton settings;
	private final List<Observer> observers = new ArrayList<>();

	public MenuBarView(SceneManager sceneManager) {
		this.sceneManager = sceneManager;
		this.setLayout(new BorderLayout());
		this.setPreferredSize(new Dimension(400, 70));
		this.setBackground(Color.WHITE);

		ImageIcon homeIcon = new ImageIcon("assets/image/in-game-buttons/home.png");
		ImageIcon settings = new ImageIcon("assets/image/in-game-buttons/settings.png");

		this.home = new JButton(resizedIcon(homeIcon));
		this.home.setPreferredSize(new Dimension(60, 60));
		this.home.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				sceneManager.showScene(GameState.TITLE_SCREEN);
			}
		});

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

	public String informations() {
		String res = "GameState";
		// //on récupère le gameState
		// switch(GameState){
		// case CHAPTER_1: res = "CHAPTER 1";
		// //etc
		// }
		return res;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}
