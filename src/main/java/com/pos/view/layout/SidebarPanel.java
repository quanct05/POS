package com.pos.view.layout;

import com.formdev.flatlaf.FlatClientProperties;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

public class SidebarPanel extends JPanel {

    private static final Color BG_SIDEBAR = new Color(15, 23, 42);
    private static final Color BG_ACTIVE = new Color(37, 99, 235);

    private final Map<String, JButton> navButtons = new LinkedHashMap<>();
    private final Consumer<String> onSelect;

    public SidebarPanel(Consumer<String> onSelect) {
        this.onSelect = onSelect;
        setLayout(new MigLayout("wrap 1, fillx, insets 16 12 16 12", "[200!, fill]"));
        setBackground(BG_SIDEBAR);

        JLabel lblGroup = new JLabel("MENU CHÍNH");
        lblGroup.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
        lblGroup.setForeground(new Color(100, 116, 139));
        add(lblGroup, "gapleft 10, gapbottom 6");
    }

    public void addMenuItem(String key, String label) {
        JButton btn = new JButton(label);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            setActive(key);
            onSelect.accept(key);
        });

        styleButton(btn, navButtons.isEmpty());
        navButtons.put(key, btn);
        add(btn, "h 40!, gapbottom 4");
    }

    public void setActive(String activeKey) {
        navButtons.forEach((key, btn) -> styleButton(btn, key.equals(activeKey)));
    }

    private void styleButton(JButton btn, boolean active) {
        btn.setFont(new Font(Font.SANS_SERIF, active ? Font.BOLD : Font.PLAIN, 13));
        if (active) {
            btn.putClientProperty(FlatClientProperties.STYLE,
                    "arc: 10; background: #2563EB; foreground: #FFFFFF; borderWidth: 0; focusWidth: 0; margin: 0,12,0,12");
        } else {
            btn.putClientProperty(FlatClientProperties.STYLE,
                    "arc: 10; background: #0F172A; foreground: #CBD5E1; hoverBackground: #1E293B; borderWidth: 0; focusWidth: 0; margin: 0,12,0,12");
        }
        btn.setBackground(active ? BG_ACTIVE : BG_SIDEBAR);
    }
}
