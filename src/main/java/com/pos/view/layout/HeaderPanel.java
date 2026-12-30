package com.pos.view.layout;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

public class HeaderPanel extends JPanel {

    public HeaderPanel() {
        setLayout(new MigLayout("fillx, insets 12 20 12 20", "[grow][right]"));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240)));

        JLabel lblBrand = new JLabel("POS DESKTOP");
        lblBrand.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        lblBrand.setForeground(new Color(15, 23, 42));
        add(lblBrand);

        JLabel lblUser = new JLabel("Admin  |  Quản trị viên");
        lblUser.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        lblUser.setForeground(new Color(100, 116, 139));

        JButton btnLogout = new JButton("Đăng xuất");
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogout.putClientProperty(FlatClientProperties.STYLE,
                "background: #F1F5F9; foreground: #334155; borderWidth: 0; focusWidth: 0; hoverBackground: #E2E8F0");
        btnLogout.addActionListener(e -> JOptionPane.showMessageDialog(this, "Đăng xuất thành công!"));

        add(lblUser, "split 2, gapright 14");
        add(btnLogout, "h 32!");
    }
}
