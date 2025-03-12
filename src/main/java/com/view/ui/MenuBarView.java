package com.view.ui;

import javax.swing.JMenuBar;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.MediaTracker;

import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import com.core.Level;

public class MenuBarView extends JMenuBar{
	private Level level;
	private JMenuItem undo;
	private JMenuItem redo;
	private JMenuItem exit;
	private JMenuItem settings;

	public MenuBarView (Level level) {
		this.setPreferredSize(new Dimension(400, 70));
		JMenu menu = new JMenu("Menu");
		this.level = level;

		ImageIcon undoIcon = new ImageIcon("assets/image/undo.png");
		ImageIcon redoIcon = new ImageIcon("assets/image/redo.png");

		System.out.println("Taille de l'icône undo : " + undoIcon.getIconWidth() + "x" + undoIcon.getIconHeight());
    	System.out.println("Taille de l'icône redo : " + redoIcon.getIconWidth() + "x" + redoIcon.getIconHeight());
    
		this.exit = new JMenuItem("Exit");
		this.settings = new JMenuItem("Settings");
		this.undo = new JMenuItem("Undo", resizedIcon(undoIcon));
		this.redo = new JMenuItem("Redo", resizedIcon(redoIcon));
		menu.add(this.undo);
		menu.add(this.redo);
		menu.add(this.exit);
		menu.add(this.settings);
		this.add(menu);
	}

	public JMenuItem getUndo() {
		return this.undo;
	}
	public JMenuItem getRedo() {
		return this.redo;
	}
	public JMenuItem getExit() {
		return this.exit;
	}
	public JMenuItem getSettings() {
		return this.settings;
	}
	public Level getLevel() {
		return this.level;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}
}
