package com.globaldocs;

import com.globaldocs.ui.MainDashboardUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainDashboardUI ui = new MainDashboardUI();
            ui.setVisible(true);
            ui.setLocationRelativeTo(null); // Centrar en pantalla
        });
    }
}
