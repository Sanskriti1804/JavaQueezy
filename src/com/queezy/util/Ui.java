package com.queezy.util;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;

public class Ui {

    public static final Color COLOR_PRIMARY = new Color(76, 110, 245);
    public static final Color COLOR_PRIMARY_DARK = new Color(54, 79, 190);
    public static final Color COLOR_BG = new Color(16, 18, 30);
    public static final Color COLOR_CARD = new Color(28, 32, 48);
    public static final Color COLOR_TEXT = new Color(240, 243, 250);
    public static final Color COLOR_TEXT_MUTED = new Color(150, 160, 190);
    public static final Color COLOR_ACCENT_SUCCESS = new Color(88, 214, 141);
    public static final Color COLOR_ACCENT_FAIL = new Color(250, 128, 114);

    public static JLabel titleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Assets.primaryFont(26f));
        label.setForeground(COLOR_TEXT);
        return label;
    }

    public static JLabel subtitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Assets.primaryFont(14f));
        label.setForeground(COLOR_TEXT_MUTED);
        return label;
    }

    public static JLabel mutedLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Assets.primaryFont(12f));
        label.setForeground(COLOR_TEXT_MUTED);
        return label;
    }

    public static JTextField textField() {
        JTextField field = new JTextField();
        styleInput(field);
        return field;
    }

    public static JPasswordField passwordField() {
        JPasswordField field = new JPasswordField();
        styleInput(field);
        return field;
    }

    private static void styleInput(JTextField field) {
        field.setFont(Assets.primaryFont(14f));
        field.setForeground(COLOR_TEXT);
        field.setBackground(new Color(20, 22, 36));
        field.setCaretColor(COLOR_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 70, 100)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    public static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(Assets.primaryFont(14f).deriveFont(Font.BOLD));
        button.setForeground(Color.WHITE);
        button.setBackground(COLOR_PRIMARY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setMargin(new Insets(0, 0, 0, 0));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return button;
    }

    public static JPanel cardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(COLOR_CARD);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        return panel;
    }

    public static void setPreferredHeight(JComponent comp, int height) {
        Dimension d = comp.getPreferredSize();
        comp.setPreferredSize(new Dimension(d.width, height));
    }
}


