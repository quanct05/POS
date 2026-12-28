package com.pos;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MainApp {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("POS Desktop");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1024, 680);
            frame.setLocationRelativeTo(null);

            frame.add(new JLabel("Hello Java Swing!", SwingConstants.CENTER));
            frame.setVisible(true);
        });
    }
}
