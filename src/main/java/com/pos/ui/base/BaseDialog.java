package com.pos.ui.base;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;
import java.awt.event.KeyEvent;

/**
 * Lớp cơ sở cho các hộp thoại modal (thêm/sửa/xác nhận).
 */
public abstract class BaseDialog extends JDialog {

    private boolean confirmed;

    protected BaseDialog(Window owner, String title) {
        super(owner, title, ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        registerEscapeClose();
    }

    protected void initLayout(JComponent content, String confirmLabel, String cancelLabel) {
        JPanel root = new JPanel(new BorderLayout(0, 14));
        root.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        root.add(content, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton btnCancel = new JButton(cancelLabel);
        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        JButton btnConfirm = new JButton(confirmLabel);
        btnConfirm.addActionListener(e -> {
            if (onConfirm()) {
                confirmed = true;
                dispose();
            }
        });

        footer.add(btnCancel);
        footer.add(btnConfirm);
        root.add(footer, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(btnConfirm);
        setContentPane(root);
        pack();
        setLocationRelativeTo(getOwner());
    }

    /**
     * Ghi đè để validate / xử lý khi nhấn nút xác nhận. Trả về true để đóng dialog.
     */
    protected boolean onConfirm() {
        return true;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    private void registerEscapeClose() {
        getRootPane().registerKeyboardAction(
                e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }
}
