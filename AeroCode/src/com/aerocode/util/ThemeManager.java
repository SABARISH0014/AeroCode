package com.aerocode.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ThemeManager {
    // GitHub Color Palette
    public static final Color GH_BG_LIGHT = new Color(246, 248, 250);
    public static final Color GH_WHITE = Color.WHITE;
    public static final Color GH_BORDER = new Color(208, 215, 222);
    public static final Color GH_BLUE = new Color(9, 105, 218);
    public static final Color GH_BLUE_HOVER = new Color(3, 83, 180);
    public static final Color GH_TEXT_MAIN = new Color(36, 41, 47);
    public static final Color GH_TEXT_MUTED = new Color(87, 96, 106);
    public static final Color GH_DANGER = new Color(207, 34, 46);

    public static final Font MAIN_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font BOLD_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font CODE_FONT = new Font("Consolas", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);

    public static void stylePrimaryButton(JButton button) {
        button.setBackground(GH_BLUE);
        button.setForeground(GH_WHITE);
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false); // Flat UI Fix
        button.setOpaque(true);             // Flat UI Fix
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(27, 31, 36, 38)),
                new EmptyBorder(6, 16, 6, 16)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { if (button.isEnabled()) button.setBackground(GH_BLUE_HOVER); }
            public void mouseExited(MouseEvent e) { if (button.isEnabled()) button.setBackground(GH_BLUE); }
        });
    }

    public static void styleSecondaryButton(JButton button) {
        button.setBackground(new Color(246, 248, 250));
        button.setForeground(GH_TEXT_MAIN);
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false); // Flat UI Fix
        button.setOpaque(true);             // Flat UI Fix
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GH_BORDER),
                new EmptyBorder(6, 16, 6, 16)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { if (button.isEnabled()) button.setBackground(new Color(243, 244, 246)); }
            public void mouseExited(MouseEvent e) { if (button.isEnabled()) button.setBackground(new Color(246, 248, 250)); }
        });
    }

    public static void styleDangerButton(JButton button) {
        styleSecondaryButton(button);
        button.setForeground(GH_DANGER);
        button.setContentAreaFilled(false); // Flat UI Fix
        button.setOpaque(true);             // Flat UI Fix
    }

    public static void styleTextField(JTextField field) {
        field.setFont(MAIN_FONT);
        field.setBackground(GH_BG_LIGHT);
        field.setForeground(GH_TEXT_MAIN);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GH_BORDER),
                new EmptyBorder(6, 8, 6, 8)
        ));
    }
}