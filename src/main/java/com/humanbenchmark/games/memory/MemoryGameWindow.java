package com.humanbenchmark.games.memory;

import com.humanbenchmark.model.MemoryResult;
import com.humanbenchmark.ui.MainWindow;
import com.humanbenchmark.ui.ModernTheme;
import com.humanbenchmark.ui.UiFactory;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MemoryGameWindow implements MainWindow.GameWindow {
    private final MainWindow mainWindow;
    private final JFrame frame;
    private final JPanel arena;
    private final JLabel status;

    private final String[] easyNames = {"Afsal", "Tom", "Afreeth", "DoberMan", "Batman",
            "Sanjay", "Joker", "Keenu", "Deadpool", "Nova"};
    private final String[] hardNames = {"Apollo", "Horizon", "Cascade", "Quantum", "Vector",
            "Pixel", "Vertex", "Orbit", "Cipher", "Matrix"};

    private int level = 5;
    private boolean hardMode;
    private int mistakes;
    private long startedAt;

    private final List<String> board = new ArrayList<>();
    private final List<JButton> cards = new ArrayList<>();
    private Integer firstCardIndex;
    private boolean hidingInProgress;

    public MemoryGameWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        frame = new JFrame("Memory Match");
        ModernTheme.configureFrame(frame, "Memory Match");
        frame.setSize(820, 620);
        frame.setMinimumSize(new Dimension(700, 520));
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        status = UiFactory.subheading("Choose a level and start the game.");

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ModernTheme.SURFACE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ModernTheme.BORDER),
                BorderFactory.createEmptyBorder(14, 18, 14, 18)));

        JLabel title = UiFactory.heading("Memory Match");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        header.add(title, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        arena = new JPanel(new GridLayout(4, 5, 10, 10));
        arena.setBackground(ModernTheme.BACKGROUND);
        arena.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel controls = new JPanel();
        controls.setBackground(ModernTheme.SURFACE);
        controls.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, ModernTheme.BORDER),
                BorderFactory.createEmptyBorder(12, 18, 12, 18)));

        JComboBox<Integer> levelSelector = new JComboBox<>();
        for (int i = 1; i <= 10; i++) {
            levelSelector.addItem(i);
        }
        levelSelector.setSelectedItem(5);

        JButton easy = UiFactory.secondaryButton("Easy");
        JButton hard = UiFactory.secondaryButton("Hard");
        JButton start = UiFactory.primaryButton("Start game");

        easy.addActionListener(event -> hardMode = false);
        hard.addActionListener(event -> hardMode = true);
        start.addActionListener(event -> {
            level = (Integer) levelSelector.getSelectedItem();
            startGame();
        });

        controls.add(new JLabel("Level"));
        controls.add(levelSelector);
        controls.add(easy);
        controls.add(hard);
        controls.add(start);

        frame.add(header, BorderLayout.NORTH);
        frame.add(arena, BorderLayout.CENTER);
        frame.add(controls, BorderLayout.SOUTH);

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
        arena.removeAll();
        status.setText("Choose a level and start the game.");
        arena.revalidate();
        arena.repaint();
        frame.setVisible(true);
    }

    private void startGame() {
        board.clear();
        cards.clear();
        arena.removeAll();
        arena.setLayout(new GridLayout(4, 5, 10, 10));
        firstCardIndex = null;
        hidingInProgress = false;
        mistakes = 0;
        startedAt = System.nanoTime();

        String[] names = hardMode ? hardNames : easyNames;
        List<String> pairValues = new ArrayList<>();
        for (int i = 0; i < level; i++) {
            pairValues.add(names[i]);
            pairValues.add(names[i]);
        }
        Collections.shuffle(pairValues);
        board.addAll(pairValues);

        while (board.size() < 20) {
            board.add("");
        }

        for (int i = 0; i < 20; i++) {
            JButton card = createCard(i);
            cards.add(card);
            arena.add(card);
        }

        status.setText("Memorize the cards — level " + level);
        arena.revalidate();
        arena.repaint();

        Timer previewTimer = new Timer(3000, event -> {
            for (JButton card : cards) {
                card.setText("");
                card.setBackground(ModernTheme.PRIMARY);
                card.setForeground(Color.WHITE);
            }
            status.setText("Find the matching pairs");
        });
        previewTimer.setRepeats(false);
        previewTimer.start();

        for (int i = 0; i < cards.size(); i++) {
            JButton card = cards.get(i);
            card.setText(board.get(i));
            card.setBackground(Color.WHITE);
            card.setForeground(ModernTheme.INK);
        }
    }

    private JButton createCard(int index) {
        JButton card = new JButton();
        card.setOpaque(true);
        card.setContentAreaFilled(true);
        card.setFocusPainted(false);
        card.setForeground(Color.WHITE);
        card.setBackground(ModernTheme.PRIMARY);
        card.setFont(card.getFont().deriveFont(Font.BOLD, 13f));
        card.setBorder(javax.swing.BorderFactory.createLineBorder(ModernTheme.PRIMARY_DARK, 2, true));

        card.addActionListener(event -> {
            if (hidingInProgress || card.isEnabled() == false) {
                return;
            }
            if (!card.getText().isBlank()) {
                return;
            }
            revealCard(index, card);
        });
        return card;
    }

    private void revealCard(int index, JButton card) {
        String value = board.get(index);
        if (value.isBlank()) {
            return;
        }

        card.setText(value);
        card.setBackground(Color.WHITE);
        card.setForeground(ModernTheme.INK);

        if (firstCardIndex == null) {
            firstCardIndex = index;
            return;
        }

        int firstIndex = firstCardIndex;
        String firstValue = board.get(firstIndex);
        if (firstIndex == index) {
            firstCardIndex = null;
            return;
        }

        if (firstValue.equals(value)) {
            board.set(firstIndex, "");
            board.set(index, "");
            cards.get(firstIndex).setEnabled(false);
            cards.get(index).setEnabled(false);
            cards.get(firstIndex).setText("");
            cards.get(index).setText("");
            cards.get(firstIndex).setBackground(new Color(220, 252, 231));
            cards.get(index).setBackground(new Color(220, 252, 231));
            cards.get(firstIndex).setForeground(ModernTheme.INK);
            cards.get(index).setForeground(ModernTheme.INK);
            firstCardIndex = null;
            checkWin();
        } else {
            mistakes++;
            status.setText("Mismatch — " + mistakes + " mistake(s)");
            hidingInProgress = true;
            Timer mismatchTimer = new Timer(650, event -> {
                cards.get(firstIndex).setText("");
                cards.get(firstIndex).setBackground(ModernTheme.PRIMARY);
                cards.get(firstIndex).setForeground(Color.WHITE);
                cards.get(index).setText("");
                cards.get(index).setBackground(ModernTheme.PRIMARY);
                cards.get(index).setForeground(Color.WHITE);
                firstCardIndex = null;
                hidingInProgress = false;
            });
            mismatchTimer.setRepeats(false);
            mismatchTimer.start();
        }
    }

    private void checkWin() {
        if (board.stream().noneMatch(value -> !value.isBlank())) {
            long elapsed = (System.nanoTime() - startedAt) / 1_000_000;
            MemoryResult result = new MemoryResult(level, hardMode, mistakes, elapsed);
            JOptionPane.showMessageDialog(frame,
                    "Level " + result.level() + " complete\n" +
                            "Mode: " + (result.hardMode() ? "Hard" : "Easy") + "\n" +
                            "Mistakes: " + result.mistakes() + "\n" +
                            "Time: " + result.elapsedMillis() + " ms",
                    "Memory Match Complete",
                    JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
            mainWindow.showMain();
        }
    }
}
