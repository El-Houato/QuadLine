package com.view;

import com.core.graph.*;
import com.core.tiles.*;
import com.core.segments.*;

import com.model.LevelEditorModel;

// Own package utils
import com.util.Observer;
import com.util.Observable;
import com.util.HitboxDebug;

// Utils
import java.util.ArrayList;
import java.util.List;

// GUI Utils
import javax.swing.*;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class LevelEditorView extends JPanel implements Observer, Observable, HitboxDebug {
	public LevelEditorView(LevelEditorModel model) {
		
	}

	@Override
	public void update(Observable o, Object arg, String action) {

	}

	@Override
	public List<Observer> getObservers() {
		// Useless

		return null;
	}
}