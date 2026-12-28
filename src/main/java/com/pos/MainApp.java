package com.pos;

import com.formdev.flatlaf.FlatLightLaf;
import com.pos.ui.base.BaseFrame;
import com.pos.ui.base.BasePanel;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.BorderLayout;

public class MainApp {

    public static void main(String[] args) {
        setupLookAndFeel();
        SwingUtilities.invokeLater(() -> {
            BaseFrame frame = new BaseFrame("Desktop Application");
            frame.registerPage("HOME", "Trang chủ", new BasePanel("Trang chủ", "Khung ứng dụng nền tảng") {
                {
                    getBodyPanel().add(new JLabel("Sẵn sàng để xây dựng các màn hình chức năng.", SwingConstants.CENTER),
                            BorderLayout.CENTER);
                }
            });
            frame.showPage("HOME");
            frame.setVisible(true);
        });
    }

    private static void setupLookAndFeel() {
        try {
            FlatLightLaf.setup();
        } catch (Exception ex) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
        }
    }
}
