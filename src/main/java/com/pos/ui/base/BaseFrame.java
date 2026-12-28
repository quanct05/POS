package com.pos.ui.base;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Khung cửa sổ chính dùng chung (TopBar + Sidebar + CardLayout), không gắn nghiệp vụ cụ thể.
 * Đăng ký màn hình bằng registerPage(key, label, panel).
 */
public class BaseFrame extends JFrame {

    private static final Color SIDEBAR_BG = new Color(30, 41, 59);
    private static final Color SIDEBAR_ACTIVE_BG = new Color(51, 65, 85);
    private static final Color SIDEBAR_FG = new Color(241, 245, 249);

    private final JPanel topBarRight = new JPanel();
    private final JPanel sidebarMenu = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);

    private final Map<String, JButton> navButtons = new LinkedHashMap<>();
    private final Map<String, BasePanel> pages = new LinkedHashMap<>();

    public BaseFrame(String appTitle) {
        setTitle(appTitle);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 680));
        setSize(1240, 760);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildTopBar(appTitle), BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel buildTopBar(String appTitle) {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(10, 18, 10, 18)
        ));

        JLabel lblTitle = new JLabel(appTitle);
        lblTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblTitle.setForeground(new Color(15, 23, 42));
        topBar.add(lblTitle, BorderLayout.WEST);

        topBarRight.setOpaque(false);
        topBar.add(topBarRight, BorderLayout.EAST);
        return topBar;
    }

    private JPanel buildSidebar() {
        sidebarMenu.setLayout(new BoxLayout(sidebarMenu, BoxLayout.Y_AXIS));
        sidebarMenu.setBackground(SIDEBAR_BG);
        sidebarMenu.setPreferredSize(new Dimension(220, 0));
        sidebarMenu.setBorder(BorderFactory.createEmptyBorder(14, 10, 14, 10));
        return sidebarMenu;
    }

    public JPanel getTopBarRight() {
        return topBarRight;
    }

    public void registerPage(String key, String menuLabel, BasePanel panel) {
        pages.put(key, panel);
        contentPanel.add(panel, key);

        JButton btn = new JButton(menuLabel);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setBackground(SIDEBAR_BG);
        btn.setForeground(SIDEBAR_FG);
        btn.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> showPage(key));

        navButtons.put(key, btn);
        sidebarMenu.add(btn);
        sidebarMenu.add(Box.createVerticalStrut(4));
        sidebarMenu.revalidate();
        sidebarMenu.repaint();
    }

    public void showPage(String key) {
        if (!pages.containsKey(key)) {
            return;
        }
        cardLayout.show(contentPanel, key);
        for (Map.Entry<String, JButton> entry : navButtons.entrySet()) {
            boolean active = entry.getKey().equals(key);
            JButton btn = entry.getValue();
            btn.setBackground(active ? SIDEBAR_ACTIVE_BG : SIDEBAR_BG);
            btn.setFont(new Font(Font.SANS_SERIF, active ? Font.BOLD : Font.PLAIN, 13));
        }
        pages.get(key).onShow();
    }
}
