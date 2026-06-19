package com.hamaili.calculator;

import javax.swing.SwingUtilities;

/**
 * Application entry point.
 *
 * Author: HAMAILI Ahmed-Imad
 */
public final class Main {
    private Main() {
        // Utility class: no instances are required.
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorFrame().setVisible(true));
    }
}
