package com.humanbenchmark.ui;

import com.humanbenchmark.games.aim.AimTrainerWindow;
import com.humanbenchmark.games.memory.MemoryGameWindow;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public final class MainWindow {
    private final JFrame frame;

    public MainWindow() {
        frame = new JFrame();
        ModernTheme.configureFrame(frame, "Human Benchmark");
        frame.setSize(760, 540);
        frame.setMinimumSize(new Dimension(680, 480));
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel hero = new JPanel(new BorderLayout());
        hero.setBackground(ModernTheme.BACKGROUND);
        hero.setBorder(BorderFactory.createEmptyBorder(42, 48, 30, 48));

        JPanel copy = new JPanel();
        copy.setOpaque(false);
        copy.setLayout(new java.awt.GridLayout(3, 1, 0, 8));

        JLabel eyebrow = new JLabel("HUMAN PERFORMANCE LAB");
        eyebrow.setForeground(ModernTheme.PRIMARY);
        eyebrow.setFont(eyebrow.getFont().deriveFont(Font.BOLD, 12f));

        JLabel title = UiFactory.heading("Test your reflexes.");
        JLabel subtitle = UiFactory.subheading("Choose a benchmark and measure how quickly you react and remember.");

        copy.add(eyebrow);
        copy.add(title);
        copy.add(subtitle);
        hero.add(copy, BorderLayout.CENTER);

        JPanel cards = new JPanel(new GridLayout(1, 2, 18, 0));
        cards.setOpaque(false);
        cards.setBorder(BorderFactory.createEmptyBorder(0, 48, 42, 48));

        cards.add(testCard(
                "Aim Trainer",
                "Accuracy & reaction speed",
                "30 precise targets",
                "Start aim test",
                () -> openGame(new AimTrainerWindow(this))));

        cards.add(testCard(
                "Memory Match",
                "Recognition & recall",
                "Levels 1 through 10",
                "Start memory test",
                () -> openGame(new MemoryGameWindow(this))));

        JPanel footer = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 8));
        footer.setBackground(ModernTheme.BACKGROUND);
        JButton instructions = UiFactory.secondaryButton("Instructions");
        JButton credits = UiFactory.secondaryButton("Credits");
        JButton exit = UiFactory.secondaryButton("Exit");

        instructions.addActionListener(event -> {
            frame.setVisible(false);
            InformationWindow.instructions(this).setVisible(true);
        });
        credits.addActionListener(event -> {
            frame.setVisible(false);
            InformationWindow.credits(this).setVisible(true);
        });
        exit.addActionListener(event -> System.exit(0));

        footer.add(instructions);
        footer.add(credits);
        footer.add(exit);

        frame.add(hero, BorderLayout.NORTH);
        frame.add(cards, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JPanel testCard(String name, String category, String detail, String action,
                            Runnable actionHandler) {
        JPanel card = UiFactory.card(18);
        card.setLayout(new BorderLayout(0, 16));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new java.awt.GridLayout(3, 1, 0, 5));

        JLabel categoryLabel = new JLabel(category.toUpperCase());
        categoryLabel.setForeground(ModernTheme.PRIMARY);
        categoryLabel.setFont(categoryLabel.getFont().deriveFont(Font.BOLD, 11f));

        JLabel title = new JLabel(name);
        title.setForeground(ModernTheme.INK);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));

        JLabel detailLabel = new JLabel(detail);
        detailLabel.setForeground(ModernTheme.MUTED);

        text.add(categoryLabel);
        text.add(title);
        text.add(detailLabel);

        JButton button = UiFactory.primaryButton(action);
        button.addActionListener(event -> actionHandler.run());

        card.add(text, BorderLayout.CENTER);
        card.add(button, BorderLayout.SOUTH);
        return card;
    }

    private void openGame(GameWindow game) {
        frame.setVisible(false);
        game.showWindow();
    }

    public void showMain() {
        frame.setVisible(true);
        frame.requestFocus();
    }

    public void showWindow() {
        frame.setVisible(true);
    }

    public interface GameWindow {
        void showWindow();
    }
}
