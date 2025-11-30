package vn.truongngo.ptit.oop.midterm.presentation.table;

import vn.truongngo.ptit.oop.midterm.presentation.config.GuiConfig;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ActionPanel extends JPanel {
    public final JButton btnView = new JButton(GuiConfig.BUTTON_VIEW);
    public final JButton btnEdit = new JButton(GuiConfig.BUTTON_EDIT);
    public final JButton btnDelete = new JButton(GuiConfig.BUTTON_DELETE);

    public ActionPanel() {
        super(new GridBagLayout());
        setOpaque(true);

        JPanel buttonWrapperPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        buttonWrapperPanel.setOpaque(false);
        buttonWrapperPanel.add(btnView);
        buttonWrapperPanel.add(btnEdit);
        buttonWrapperPanel.add(btnDelete);

        add(buttonWrapperPanel, new GridBagConstraints());
    }

    public void addActionListener(ActionListener listener) {
        btnView.addActionListener(listener);
        btnEdit.addActionListener(listener);
        btnDelete.addActionListener(listener);
    }
}