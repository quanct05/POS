package com.pos.view.home;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

public class HomePanel extends JPanel {

    public HomePanel() {
        setLayout(new MigLayout("wrap 1, fillx, insets 0", "[grow, fill]"));
        setOpaque(false);

        JLabel lblTitle = new JLabel("Tổng quan hôm nay");
        lblTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        lblTitle.setForeground(new Color(15, 23, 42));
        add(lblTitle, "gapbottom 2");

        JLabel lblSub = new JLabel("Theo dõi nhanh tình hình bán hàng và tồn kho");
        lblSub.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        lblSub.setForeground(new Color(100, 116, 139));
        add(lblSub, "gapbottom 16");

        JPanel kpiRow = new JPanel(new MigLayout("fillx, insets 0, gap 16", "[grow, fill][grow, fill][grow, fill]"));
        kpiRow.setOpaque(false);
        kpiRow.add(createKpiCard("Doanh thu hôm nay", "0 đ", new Color(37, 99, 235)));
        kpiRow.add(createKpiCard("Số hóa đơn", "0", new Color(16, 185, 129)));
        kpiRow.add(createKpiCard("Sản phẩm sắp hết", "0", new Color(245, 158, 11)));
        add(kpiRow, "gapbottom 18");

        JPanel welcomeCard = new JPanel(new BorderLayout());
        welcomeCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        welcomeCard.putClientProperty(FlatClientProperties.STYLE,
                "arc: 14; background: #FFFFFF; border: 1,1,1,1,#E2E8F0");
        welcomeCard.add(
                new JLabel("Chọn một mục ở menu bên trái để bắt đầu xây dựng chức năng.", SwingConstants.CENTER),
                BorderLayout.CENTER
        );
        add(welcomeCard, "grow, pushy");
    }

    private JPanel createKpiCard(String label, String value, Color accentColor) {
        JPanel card = new JPanel(new MigLayout("wrap 1, fillx, insets 18 20 18 20"));
        card.putClientProperty(FlatClientProperties.STYLE,
                "arc: 14; background: #FFFFFF; border: 1,1,1,1,#E2E8F0");

        JLabel lblName = new JLabel(label);
        lblName.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        lblName.setForeground(new Color(100, 116, 139));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        lblValue.setForeground(accentColor);

        card.add(lblName, "gapbottom 6");
        card.add(lblValue);
        return card;
    }
}
