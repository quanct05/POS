package com.pos.ui.base;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

/**
 * Lớp cơ sở cho mọi màn hình con (Header + BodyPanel + lifecycle hook onShow).
 */
public class BasePanel extends JPanel {

    private final JPanel bodyPanel = new JPanel(new BorderLayout());

    public BasePanel(String title, String subtitle) {
        setLayout(new BorderLayout(0, 14));
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        setBackground(new Color(248, 250, 252));

        JPanel header = new JPanel(new BorderLayout(0, 4));
        header.setOpaque(false);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        lblTitle.setForeground(new Color(15, 23, 42));
        header.add(lblTitle, BorderLayout.NORTH);

        if (subtitle != null && !subtitle.isBlank()) {
            JLabel lblSubtitle = new JLabel(subtitle);
            lblSubtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            lblSubtitle.setForeground(new Color(100, 116, 139));
            header.add(lblSubtitle, BorderLayout.CENTER);
        }

        add(header, BorderLayout.NORTH);

        bodyPanel.setBackground(Color.WHITE);
        bodyPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        add(bodyPanel, BorderLayout.CENTER);
    }

    public JPanel getBodyPanel() {
        return bodyPanel;
    }

    /**
     * Được gọi tự động mỗi khi màn hình được chuyển tới trên BaseFrame.
     */
    public void onShow() {
    }
}
