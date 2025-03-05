package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.util.Observable;
import java.awt.*;

public class ChallengeModeView extends JPanel implements Observable {
    public ChallengeModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Challenge Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        JPanel centerPanel = new JPanel(new GridBagLayout());

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
