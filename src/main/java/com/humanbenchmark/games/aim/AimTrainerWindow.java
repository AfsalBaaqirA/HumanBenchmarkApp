package com.humanbenchmark.games.aim;

import com.humanbenchmark.model.AimResult;
import com.humanbenchmark.ui.MainWindow;
import com.humanbenchmark.ui.ModernTheme;
import com.humanbenchmark.ui.UiFactory;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public final class AimTrainerWindow implements MainWindow.GameWindow {
    private static final int TARGET_COUNT = 30;
    private static final int TARGET_SIZE = 38;

    private final MainWindow mainWindow;
    private final JFrame frame;
    private final JPanel arena;
    private final JLabel progress;
    private final Random random = new Random();

    private int targetsCompleted;
    private int misses;
    private long startedAt;

    public AimTrainerWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        frame = new JFrame("Aim Trainer");
        ModernTheme.configureFrame(frame, "Aim Trainer");
        frame.setSize(820, 620);
        frame.setMinimumSize(new Dimension(700, 520));
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        progress = UiFactory.subheading("0 / " + TARGET_COUNT + " targets");
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(true);
        header.setBackground(ModernTheme.SURFACE);
        header.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, ModernTheme.BORDER));
        header.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                header.getBorder(), javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18)));

        JLabel title = UiFactory.heading("Aim Trainer");
        title.setFont(title.getFont().deriveFont(java.awt.Font.BOLD, 20f));
        header.add(title, BorderLayout.WEST);
        header.add(progress, BorderLayout.EAST);

        arena = new JPanel(null);
        arena.setBackground(ModernTheme.BACKGROUND);
        arena.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                if (targetsCompleted < TARGET_COUNT && startedAt > 0) {
                    misses++;
                }
            }
        });

        frame.add(header, BorderLayout.NORTH);
        frame.add(arena, BorderLayout.CENTER);

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent event) {
                mainWindow.showMain();
            }
        });

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    @Override
    public void showWindow() {
        targetsCompleted = 0;
        misses = 0;
        startedAt = System.nanoTime();
        progress.setText("0 / " + TARGET_COUNT + " targets");
        arena.removeAll();
        createTarget();
        frame.setVisible(true);
    }

    private void createTarget() {
        Dimension size = arena.getSize();
        if (size.width < TARGET_SIZE || size.height < TARGET_SIZE) {
            size = new Dimension(800, 540);
        }

        int x = random.nextInt(Math.max(1, size.width - TARGET_SIZE));
        int y = random.nextInt(Math.max(1, size.height - TARGET_SIZE));

        JButton target = new JButton();
        target.setBounds(new java.awt.Rectangle(new Point(x, y), new Dimension(TARGET_SIZE, TARGET_SIZE)));
        target.setOpaque(true);
        target.setContentAreaFilled(true);
        target.setBackground(ModernTheme.PRIMARY);
        target.setBorder(javax.swing.BorderFactory.createLineBorder(ModernTheme.PRIMARY_DARK, 3, true));
        target.setFocusPainted(false);

        target.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                event.consume();
                arena.remove(target);
                targetsCompleted++;
                progress.setText(targetsCompleted + " / " + TARGET_COUNT + " targets");

                if (targetsCompleted >= TARGET_COUNT) {
                    finishGame();
                } else {
                    createTarget();
                }
                arena.revalidate();
                arena.repaint();
            }
        });

        arena.add(target);
        arena.revalidate();
        arena.repaint();
    }

    private void finishGame() {
        long elapsed = (System.nanoTime() - startedAt) / 1_000_000;
        int attemptedClicks = TARGET_COUNT + misses;
        double accuracy = attemptedClicks == 0 ? 100.0 :
                (TARGET_COUNT * 100.0) / attemptedClicks;
        long average = elapsed / TARGET_COUNT;

        AimResult result = new AimResult(TARGET_COUNT, misses, accuracy, elapsed, average);

        JOptionPane.showMessageDialog(frame,
                "Accuracy: " + String.format("%.1f%%", result.accuracyPercent()) + "\n" +
                        "Missed clicks: " + result.missedClicks() + "\n" +
                        "Average response: " + result.averageResponseMillis() + " ms\n" +
                        "Total time: " + result.elapsedMillis() + " ms",
                "Aim Trainer Complete",
                JOptionPane.INFORMATION_MESSAGE);

        frame.dispose();
        mainWindow.showMain();
    }
}
