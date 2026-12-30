package com.pos.view;

import com.pos.view.common.PlaceholderPanel;
import com.pos.view.home.HomePanel;
import com.pos.view.layout.HeaderPanel;
import com.pos.view.layout.SidebarPanel;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);
    private final SidebarPanel sidebar;

    public MainFrame() {
        setTitle("POS Desktop");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1160, 720);
        setMinimumSize(new Dimension(960, 620));
        setLocationRelativeTo(null);

        Color appBg = new Color(248, 250, 252);
        getContentPane().setBackground(appBg);

        content.setBackground(appBg);
        content.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        sidebar = new SidebarPanel(key -> cardLayout.show(content, key));

        registerPage("HOME", "Trang chủ", new HomePanel());
        registerPage("POS", "Bán hàng (POS)",
                new PlaceholderPanel("Bán hàng (POS)", "Quét mã vạch, thêm sản phẩm vào giỏ và thanh toán tại quầy"));
        registerPage("PRODUCT", "Sản phẩm",
                new PlaceholderPanel("Quản lý sản phẩm", "Danh sách sản phẩm, giá nhập, giá bán và tồn kho"));
        registerPage("INVOICE", "Hóa đơn",
                new PlaceholderPanel("Quản lý hóa đơn", "Tra cứu hóa đơn, in lại và xử lý trả hàng"));
        registerPage("REPORT", "Báo cáo",
                new PlaceholderPanel("Báo cáo & thống kê", "Doanh thu theo ngày/tháng và xuất báo cáo Excel"));

        add(new HeaderPanel(), BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
    }

    private void registerPage(String key, String menuLabel, JPanel panel) {
        content.add(panel, key);
        sidebar.addMenuItem(key, menuLabel);
    }
}
