package vn.truongngo.ptit.oop.midterm.presentation.builder;

import vn.truongngo.ptit.oop.midterm.presentation.layer.CourseDetailDialog;
import vn.truongngo.ptit.oop.midterm.presentation.config.GuiConfig;

import javax.swing.*;
import java.awt.*;

public class CourseDetailDialogBuilder {

    private final CourseDetailDialog dialog;

    public CourseDetailDialogBuilder(CourseDetailDialog dialog) {
        this.dialog = dialog;
    }

    public void build() {
        dialog.setLayout(new BorderLayout(GuiConfig.LAYOUT_GAP, GuiConfig.LAYOUT_GAP));
        dialog.add(createFormPanel(), BorderLayout.CENTER);
        dialog.add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(GuiConfig.DIALOG_FORM_BORDER);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;
        gbc.insets = GuiConfig.LABEL_INSETS;

        panel.add(new JLabel(GuiConfig.LABEL_ID), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtId(new JTextField(20));
        panel.add(dialog.getTxtId(), gbc);

        gbc.gridy = ++y; gbc.gridx = 0; gbc.weightx = 0; gbc.insets = GuiConfig.LABEL_INSETS;
        panel.add(new JLabel(GuiConfig.LABEL_CODE), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtCode(new JTextField());
        panel.add(dialog.getTxtCode(), gbc);

        gbc.gridy = ++y; gbc.gridx = 0; gbc.weightx = 0; gbc.insets = GuiConfig.LABEL_INSETS;
        panel.add(new JLabel(GuiConfig.LABEL_NAME), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtName(new JTextField());
        panel.add(dialog.getTxtName(), gbc);

        gbc.gridy = ++y; gbc.gridx = 0; gbc.weightx = 0; gbc.insets = GuiConfig.LABEL_INSETS;
        panel.add(new JLabel(GuiConfig.LABEL_FEE), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtFee(new JTextField());
        panel.add(dialog.getTxtFee(), gbc);

        gbc.gridy = ++y; gbc.gridx = 0; gbc.weightx = 0; gbc.insets = GuiConfig.LABEL_INSETS;
        panel.add(new JLabel(GuiConfig.LABEL_DURATION), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtDuration(new JTextField());
        panel.add(dialog.getTxtDuration(), gbc);

        gbc.gridy = ++y; gbc.gridx = 0; gbc.weightx = 0; gbc.insets = GuiConfig.LABEL_INSETS;
        panel.add(new JLabel(GuiConfig.LABEL_DESCRIPTION), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtDescription(new JTextField());
        panel.add(dialog.getTxtDescription(), gbc);

        gbc.gridy = ++y; gbc.gridx = 0; gbc.weightx = 0; gbc.insets = GuiConfig.LABEL_INSETS;
        panel.add(new JLabel(GuiConfig.LABEL_CREATOR), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.insets = GuiConfig.FIELD_INSETS;
        dialog.setTxtCreator(new JTextField());
        panel.add(dialog.getTxtCreator(), gbc);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, GuiConfig.LAYOUT_GAP, GuiConfig.LAYOUT_GAP));
        dialog.setBtnSave(new JButton(GuiConfig.BUTTON_SAVE));
        dialog.setBtnCancel(new JButton(GuiConfig.BUTTON_CANCEL));
        dialog.setBtnReset(new JButton(GuiConfig.BUTTON_RESET));

        dialog.getBtnSave().addActionListener(dialog::onSave);
        dialog.getBtnCancel().addActionListener(e -> dialog.dispose());
        dialog.getBtnReset().addActionListener(dialog::onReset);

        panel.add(dialog.getBtnSave());
        panel.add(dialog.getBtnReset());
        panel.add(dialog.getBtnCancel());
        return panel;
    }
}