package com.view.components;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * <h1>CustomSpinner</h1>
 * <p>
 * The <b>CustomSpinner</b> class is a generic, customizable spinner component
 * that allows users
 * to cycle through a list of values using increment and decrement buttons. It
 * supports
 * custom value formatting and callback actions on value change.
 * </p>
 *
 * <h2>Features:</h2>
 * <ul>
 * <li>Customizable value formatting via a formatter function.</li>
 * <li>Callback support for value changes via a consumer.</li>
 * <li>Stylized buttons and labels for a modern UI appearance.</li>
 * </ul>
 *
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * List&lt;String&gt; values = Arrays.asList("Option 1", "Option 2", "Option 3");
 * CustomSpinner&lt;String&gt; spinner = new CustomSpinner&lt;&gt;(
 *         values,
 *         value -> System.out.println("Selected value: " + value),
 *         String::toUpperCase);
 * </pre>
 *
 * @param <T> The type of values displayed in the spinner.
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class CustomSpinner<T> extends JPanel {
    private final List<T> values;
    private JLabel valueLabel;
    private int currentValueIndex = 0;
    private JButton decrementButton;
    private JButton incrementButton;
    private T currentValue;
    private Consumer<T> valueChangedCallback; // Action to execute when value changes
    private Function<T, String> valueFormatter; // Function to format values

    /**
     * Constructs a CustomSpinner with a list of values, a default value, a
     * callback, and a formatter.
     *
     * @param values               The list of values to display in the spinner.
     * @param defaultValue         The default selected value.
     * @param valueChangedCallback The callback to execute when the value changes.
     * @param valueFormatter       The function to format the value for display.
     * @throws IllegalArgumentException if the values list is null or empty.
     */
    public CustomSpinner(List<T> values, T defaultValue, Consumer<T> valueChangedCallback,
            Function<T, String> valueFormatter) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("The values list cannot be empty.");
        }
        this.values = values;
        this.valueChangedCallback = valueChangedCallback;
        this.valueFormatter = valueFormatter != null ? valueFormatter : Object::toString;
        this.currentValue = values.get(currentValueIndex);

        // Find the index corresponding to the default value
        int index = values.indexOf(defaultValue);
        this.currentValueIndex = index >= 0 ? index : 0;
        this.currentValue = values.get(currentValueIndex);

        // Create and style the label
        valueLabel = new JLabel(this.valueFormatter.apply(currentValue), JLabel.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setOpaque(true);
        valueLabel.setBackground(new Color(50, 50, 50));
        valueLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Create and style the buttons
        decrementButton = createStyledButton("<");
        incrementButton = createStyledButton(">");

        // Add actions to the buttons
        decrementButton.addActionListener(e -> updateValueAndNotify(-1));
        incrementButton.addActionListener(e -> updateValueAndNotify(1));

        // Layout with horizontal BoxLayout and spacing
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setOpaque(false);
        add(decrementButton);
        add(Box.createRigidArea(new Dimension(10, 0)));
        add(valueLabel);
        add(Box.createRigidArea(new Dimension(10, 0)));
        add(incrementButton);
    }

    /**
     * Updates the current value based on the direction and notifies the callback.
     *
     * @param changeDirection The direction of the change (-1 for decrement, 1 for
     *                        increment).
     */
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

    /**
     * Creates a stylized button with custom colors and hover effects.
     *
     * @param text The text to display on the button.
     * @return A stylized <code>JButton</code>.
     */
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

    /**
     * Returns the label displaying the current value.
     *
     * @return The <code>JLabel</code> displaying the current value.
     */
    public JLabel getValueLabel() {
        return valueLabel;
    }

    /**
     * Returns the decrement button.
     *
     * @return The <code>JButton</code> for decrementing the value.
     */
    public JButton getDecrementButton() {
        return decrementButton;
    }

    /**
     * Returns the increment button.
     *
     * @return The <code>JButton</code> for incrementing the value.
     */
    public JButton getIncrementButton() {
        return incrementButton;
    }
}