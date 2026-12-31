package com.humanbenchmark.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public final class UiFactory {
    private UiFactory() {
    }

    public static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, ModernTheme.PRIMARY, Color.WHITE);
        return button;
    }

    public static JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, ModernTheme.SURFACE, ModernTheme.INK);
        button.setBorder(BorderFactory.createLineBorder(ModernTheme.BORDER, 1, true));
        return button;
    }

    private static void styleButton(JButton button, Color background, Color foreground) {
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        button.setFont(button.getFont().deriveFont(Font.BOLD, 14f));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));

        final Color normalBackground = background;
        final Color normalForeground = foreground;
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent event) {
                if (normalBackground.equals(ModernTheme.PRIMARY)) {
                    button.setBackground(ModernTheme.PRIMARY_DARK);
                    button.setForeground(Color.WHITE);
                } else {
                    button.setBackground(new Color(241, 245, 249));
                    button.setForeground(ModernTheme.INK);
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent event) {
                button.setBackground(normalBackground);
                button.setForeground(normalForeground);
            }
        });
    }

    public static JLabel heading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 28f));
        label.setForeground(ModernTheme.INK);
        return label;
    }

    public static JLabel subheading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.PLAIN, 15f));
        label.setForeground(ModernTheme.MUTED);
        return label;
    }

    public static JTextArea readOnlyTextArea(String text) {
        JTextArea area = new JTextArea(text);
        area.setEditable(false);
        area.setOpaque(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setForeground(ModernTheme.INK);
        area.setFont(area.getFont().deriveFont(Font.PLAIN, 14f));
        area.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        return area;
    }

    public static JPanel card(int radius) {
        JPanel panel = new JPanel();
        panel.setBackground(ModernTheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ModernTheme.BORDER),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        return panel;
    }

    public static GridBagConstraints constraints(int gridY) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = gridY;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(6, 0, 6, 0);
        return constraints;
    }
}
