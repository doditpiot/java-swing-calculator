package com.hamaili.calculator;

import com.hamaili.calculator.CalculatorEngine.Operation;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Main Swing window for the calculator.
 *
 * The frame owns the visual components and delegates all calculations to
 * CalculatorEngine. This separation avoids having arithmetic rules mixed with
 * button layout code.
 *
 * Author: HAMAILI Ahmed-Imad
 */
public class CalculatorFrame extends JFrame {
    private final CalculatorEngine engine = new CalculatorEngine();
    private final JLabel display = new JLabel("0", SwingConstants.RIGHT);
    private final JLabel status = new JLabel("Ready", SwingConstants.RIGHT);

    public CalculatorFrame() {
        super("Java Swing Calculator");
        configureWindow();
        buildLayout();
        registerKeyboardShortcuts();
    }

    private void configureWindow() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(330, 470));
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void buildLayout() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(CalculatorTheme.BACKGROUND);
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setContentPane(root);

        root.add(buildDisplayPanel(), BorderLayout.NORTH);
        root.add(buildButtonPanel(), BorderLayout.CENTER);

        pack();
    }

    private JPanel buildDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.setBackground(CalculatorTheme.DISPLAY_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 14, 12, 14));

        display.setFont(CalculatorTheme.DISPLAY_FONT);
        display.setForeground(CalculatorTheme.DISPLAY_TEXT);
        display.setBackground(CalculatorTheme.DISPLAY_BACKGROUND);
        display.setOpaque(true);

        status.setFont(CalculatorTheme.SMALL_FONT);
        status.setForeground(CalculatorTheme.BORDER);
        status.setBackground(CalculatorTheme.DISPLAY_BACKGROUND);
        status.setOpaque(true);

        panel.add(status, BorderLayout.NORTH);
        panel.add(display, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CalculatorTheme.BACKGROUND);

        addButton(panel, "C", 0, 0, 1, () -> updateDisplay(engine.clear()), ButtonStyle.ACTION);
        addButton(panel, "DEL", 1, 0, 1, () -> updateDisplay(engine.backspace()), ButtonStyle.ACTION);
        addButton(panel, "/", 2, 0, 1, () -> selectOperation(Operation.DIVIDE), ButtonStyle.OPERATOR);
        addButton(panel, "*", 3, 0, 1, () -> selectOperation(Operation.MULTIPLY), ButtonStyle.OPERATOR);

        addDigitRow(panel, 7, 8, 9, 1);
        addButton(panel, "-", 3, 1, 1, () -> selectOperation(Operation.SUBTRACT), ButtonStyle.OPERATOR);

        addDigitRow(panel, 4, 5, 6, 2);
        addButton(panel, "+", 3, 2, 1, () -> selectOperation(Operation.ADD), ButtonStyle.OPERATOR);

        addDigitRow(panel, 1, 2, 3, 3);
        addTallButton(panel, "=", 3, 3, () -> updateDisplay(engine.evaluate()), ButtonStyle.EQUALS);

        addButton(panel, "0", 0, 4, 2, () -> updateDisplay(engine.inputDigit(0)), ButtonStyle.DIGIT);
        addButton(panel, ".", 2, 4, 1, () -> updateDisplay(engine.inputDecimalPoint()), ButtonStyle.DIGIT);

        return panel;
    }

    private void addDigitRow(JPanel panel, int first, int second, int third, int row) {
        addButton(panel, Integer.toString(first), 0, row, 1, () -> updateDisplay(engine.inputDigit(first)), ButtonStyle.DIGIT);
        addButton(panel, Integer.toString(second), 1, row, 1, () -> updateDisplay(engine.inputDigit(second)), ButtonStyle.DIGIT);
        addButton(panel, Integer.toString(third), 2, row, 1, () -> updateDisplay(engine.inputDigit(third)), ButtonStyle.DIGIT);
    }


    private void addTallButton(JPanel panel, String text, int x, int y, Runnable action, ButtonStyle style) {
        JButton button = new JButton(text);
        button.setFont(CalculatorTheme.BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(CalculatorTheme.BORDER));
        button.setPreferredSize(new Dimension(64, 126));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.setBackground(style.background);
        button.setForeground(style.foreground);
        button.addActionListener(event -> action.run());

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = x;
        constraints.gridy = y;
        constraints.gridheight = 2;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weightx = 1.0;
        constraints.weighty = 2.0;
        constraints.insets = new Insets(5, 5, 5, 5);
        panel.add(button, constraints);
    }

    private void addButton(JPanel panel, String text, int x, int y, int width, Runnable action, ButtonStyle style) {
        JButton button = new JButton(text);
        button.setFont(CalculatorTheme.BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(CalculatorTheme.BORDER));
        button.setPreferredSize(new Dimension(width == 2 ? 138 : 64, 58));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.setBackground(style.background);
        button.setForeground(style.foreground);
        button.addActionListener(event -> action.run());

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = x;
        constraints.gridy = y;
        constraints.gridwidth = width;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weightx = width;
        constraints.weighty = 1.0;
        constraints.insets = new Insets(5, 5, 5, 5);
        panel.add(button, constraints);
    }

    private void selectOperation(Operation operation) {
        updateDisplay(engine.chooseOperation(operation));
        status.setText("Selected operation: " + operation.getSymbol());
    }

    private void updateDisplay(String text) {
        display.setText(text);
        Operation operation = engine.getPendingOperation();
        status.setText(operation == null ? "Ready" : "Selected operation: " + operation.getSymbol());
    }

    private void registerKeyboardShortcuts() {
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                handleKey(event);
            }
        });
    }

    private void handleKey(KeyEvent event) {
        char key = event.getKeyChar();

        if (Character.isDigit(key)) {
            updateDisplay(engine.inputDigit(Character.getNumericValue(key)));
            return;
        }

        switch (key) {
            case '+':
                selectOperation(Operation.ADD);
                break;
            case '-':
                selectOperation(Operation.SUBTRACT);
                break;
            case '*':
            case 'x':
            case 'X':
                selectOperation(Operation.MULTIPLY);
                break;
            case '/':
                selectOperation(Operation.DIVIDE);
                break;
            case '.':
            case ',':
                updateDisplay(engine.inputDecimalPoint());
                break;
            case '=':
            case '\n':
                updateDisplay(engine.evaluate());
                break;
            default:
                if (event.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    updateDisplay(engine.backspace());
                } else if (event.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    updateDisplay(engine.clear());
                } else if (event.getKeyCode() == KeyEvent.VK_ENTER) {
                    updateDisplay(engine.evaluate());
                }
                break;
        }
    }

    private enum ButtonStyle {
        DIGIT(CalculatorTheme.DIGIT_BACKGROUND, CalculatorTheme.DIGIT_TEXT),
        OPERATOR(CalculatorTheme.OPERATOR_BACKGROUND, CalculatorTheme.OPERATOR_TEXT),
        ACTION(CalculatorTheme.ACTION_BACKGROUND, CalculatorTheme.ACTION_TEXT),
        EQUALS(CalculatorTheme.EQUALS_BACKGROUND, CalculatorTheme.EQUALS_TEXT);

        private final java.awt.Color background;
        private final java.awt.Color foreground;

        ButtonStyle(java.awt.Color background, java.awt.Color foreground) {
            this.background = background;
            this.foreground = foreground;
        }
    }
}
