package com.humanbenchmark.ui;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

public final class InformationWindow {
    private InformationWindow() {
    }

    public static JFrame instructions(MainWindow mainWindow) {
        JFrame frame = contentFrame("Instructions", mainWindow);
        JPanel card = UiFactory.card(18);
        card.setLayout(new BorderLayout(0, 14));

        JLabel title = UiFactory.heading("How to play");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));

        JTextArea instructions = UiFactory.readOnlyTextArea(
                "Aim Trainer\n" +
                "Click 30 targets as quickly and accurately as possible. Missed arena clicks count as mistakes. " +
                "The result window shows accuracy, missed clicks, average response time, and total time.\n\n" +
                "Memory Match\n" +
                "Choose a level from 1 to 10 and an Easy or Hard word set. Memorize the cards during the preview. " +
                "After the cards hide, find every matching pair. Incorrect pairs count as mistakes.");

        card.add(title, BorderLayout.NORTH);
        card.add(instructions, BorderLayout.CENTER);
        frame.add(card, BorderLayout.CENTER);
        return frame;
    }

    public static JFrame credits(MainWindow mainWindow) {
        JFrame frame = contentFrame("Credits", mainWindow);
        JPanel card = UiFactory.card(18);
        card.setLayout(new BorderLayout(0, 14));

        JLabel title = UiFactory.heading("Credits");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));

        JTextArea credits = UiFactory.readOnlyTextArea(
                "Original developers\n" +
                "Afsal Baaqir A\nAfreeth S\nSanjay Karthick\n\n" +
                "Refactored and modernized as a Java 21 Maven application.");

        card.add(title, BorderLayout.NORTH);
        card.add(credits, BorderLayout.CENTER);
        frame.add(card, BorderLayout.CENTER);
        return frame;
    }

    private static JFrame contentFrame(String title, MainWindow mainWindow) {
        JFrame frame = new JFrame(title);
        ModernTheme.configureFrame(frame, title);
        frame.setSize(560, 420);
        frame.setMinimumSize(new Dimension(500, 380));
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(ModernTheme.BACKGROUND);
        frame.add(javax.swing.Box.createHorizontalStrut(1), BorderLayout.WEST);
        frame.add(javax.swing.Box.createHorizontalStrut(1), BorderLayout.EAST);

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent event) {
                mainWindow.showMain();
            }
        });
        return frame;
    }
}
