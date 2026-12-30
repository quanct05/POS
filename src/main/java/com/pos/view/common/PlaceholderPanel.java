package com.pos.view.common;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

public class PlaceholderPanel extends JPanel {

    public PlaceholderPanel(String title, String subtitle) {
        setLayout(new MigLayout("wrap 1, fill, insets 0", "[grow, fill]"));
        setOpaque(false);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        lblTitle.setForeground(new Color(15, 23, 42));
        add(lblTitle, "gapbottom 2");

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        lblSub.setForeground(new Color(100, 116, 139));
        add(lblSub, "gapbottom 16");

        JPanel body = new JPanel(new BorderLayout());
        body.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        body.putClientProperty(FlatClientProperties.STYLE,
                "arc: 14; background: #FFFFFF; border: 1,1,1,1,#E2E8F0");
        body.add(new JLabel("Nội dung màn hình \"" + title + "\"", SwingConstants.CENTER), BorderLayout.CENTER);
        add(body, "grow, pushy");
    }
}
