package com.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.SceneManager;
import com.core.Level;
import com.view.ui.LevelView;

public class LevelDisplay extends JPanel{
	private LevelView levelView;
	private MenuBarView menuBar;

	public LevelDisplay(Level level, SceneManager manager) {
		this.levelView = new LevelView(level);
        this.menuBar = new MenuBarView(manager);

        this.setLayout(new BorderLayout());
        this.add(menuBar, BorderLayout.NORTH);
        this.add(levelView, BorderLayout.CENTER);
	}

}
