package com.humanbenchmark.app;

import com.humanbenchmark.ui.ModernTheme;
import com.humanbenchmark.ui.MainWindow;

import javax.swing.SwingUtilities;

public final class HumanBenchmarkApp {
    private HumanBenchmarkApp() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ModernTheme.install();
            new MainWindow().showWindow();
        });
    }
}
