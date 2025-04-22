package com.view.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class CustomSpinner<T> extends JPanel {
    private final List<T> values;
    private JLabel valueLabel;
    private int currentValueIndex = 0;
    private JButton decrementButton;
    private JButton incrementButton;
    private T currentValue;
    private Consumer<T> valueChangedCallback; // Action à exécuter lors du changement de valeur
    private Function<T, String> valueFormatter; // Fonction pour formater les valeurs

    // Constructeur général avec action personnalisée et formatage
    public CustomSpinner(List<T> values,T defaultValue, Consumer<T> valueChangedCallback, Function<T, String> valueFormatter) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("La liste des valeurs ne peut pas être vide.");
        }
        this.values = values;
        this.valueChangedCallback = valueChangedCallback;
        this.valueFormatter = valueFormatter != null ? valueFormatter : Object::toString;
        this.currentValue = values.get(currentValueIndex);

        // Trouver l'index correspondant à la valeur par défaut
        int index = values.indexOf(defaultValue);
        this.currentValueIndex = index >= 0 ? index : 0;
        this.currentValue = values.get(currentValueIndex);

        // Création et style du label
        valueLabel = new JLabel(this.valueFormatter.apply(currentValue), JLabel.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setOpaque(true);
        valueLabel.setBackground(new Color(50, 50, 50));
        valueLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Création des boutons stylisés
        decrementButton = createStyledButton("<");
        incrementButton = createStyledButton(">");

        // Ajout des actions aux boutons
        decrementButton.addActionListener(e -> updateValueAndNotify(-1));
        incrementButton.addActionListener(e -> updateValueAndNotify(1));

        // Mise en page avec BoxLayout horizontal et espaces
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setOpaque(false); // Transparent pour laisser transparaître le fond du parent
        add(decrementButton);
        add(Box.createRigidArea(new Dimension(10, 0)));
        add(valueLabel);
        add(Box.createRigidArea(new Dimension(10, 0)));
        add(incrementButton);
    }

    private void updateValueAndNotify(int changeDirection) {
        currentValueIndex += changeDirection;
        if (currentValueIndex < 0) {
            currentValueIndex = values.size() - 1;
        } else if (currentValueIndex >= values.size()) {
            currentValueIndex = 0;
        }
        currentValue = values.get(currentValueIndex);
        valueLabel.setText(valueFormatter.apply(currentValue));
        if (valueChangedCallback != null) {
            valueChangedCallback.accept(currentValue);
        }
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        Dimension size = new Dimension(50, 50);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setMinimumSize(size);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(135, 206, 250));
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
        button.setFocusPainted(false);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(70, 130, 180));
            }
            @Override
            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(135, 206, 250));
            }
        });
        return button;
    }

    // Accesseurs pour récupérer les composants
    public JLabel getValueLabel() {
        return valueLabel;
    }

    public JButton getDecrementButton() {
        return decrementButton;
    }

    public JButton getIncrementButton() {
        return incrementButton;
    }
}
