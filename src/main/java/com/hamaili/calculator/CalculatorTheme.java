package com.hamaili.calculator;

import java.awt.Color;
import java.awt.Font;

/**
 * Shared colors and fonts used by the calculator Swing interface.
 *
 * Author: HAMAILI Ahmed-Imad
 */
public final class CalculatorTheme {
    public static final Color BACKGROUND = new Color(245, 247, 251);
    public static final Color PANEL = new Color(255, 255, 255);
    public static final Color DISPLAY_BACKGROUND = new Color(17, 24, 39);
    public static final Color DISPLAY_TEXT = new Color(248, 250, 252);
    public static final Color DIGIT_BACKGROUND = new Color(255, 255, 255);
    public static final Color DIGIT_TEXT = new Color(15, 23, 42);
    public static final Color OPERATOR_BACKGROUND = new Color(238, 242, 255);
    public static final Color OPERATOR_TEXT = new Color(67, 56, 202);
    public static final Color ACTION_BACKGROUND = new Color(254, 242, 242);
    public static final Color ACTION_TEXT = new Color(185, 28, 28);
    public static final Color EQUALS_BACKGROUND = new Color(79, 70, 229);
    public static final Color EQUALS_TEXT = new Color(255, 255, 255);
    public static final Color BORDER = new Color(226, 232, 240);

    public static final Font DISPLAY_FONT = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 18);

    private CalculatorTheme() {
        // Central theme constants only.
    }
}
