package vn.truongngo.ptit.oop.midterm.presentation.layer;

import vn.truongngo.ptit.oop.midterm.domain.Course;
import vn.truongngo.ptit.oop.midterm.presentation.builder.CourseDetailDialogBuilder;
import vn.truongngo.ptit.oop.midterm.presentation.config.GuiConfig;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CourseDetailDialog extends JDialog {

    public enum DialogMode {
        VIEW, ADD, EDIT
    }

    private JTextField txtId, txtCode, txtName, txtFee, txtDuration, txtDescription, txtCreator;
    private JButton btnSave, btnCancel, btnReset;
    
    private Course resultCourse;

    public CourseDetailDialog(Frame owner, DialogMode mode, Course course) {
        super(owner, true);
        this.resultCourse = null;

        new CourseDetailDialogBuilder(this).build();
        configureForMode(mode, course);
        
        pack();
        setLocationRelativeTo(owner);
    }

    public void configureForMode(DialogMode mode, Course course) {
        if (course != null) {
            txtId.setText(String.valueOf(course.getId()));
            txtCode.setText(course.getCode());
            txtName.setText(course.getName());
            txtFee.setText(String.valueOf(course.getFee()));
            txtDuration.setText(String.valueOf(course.getDuration()));
            txtDescription.setText(course.getDescription());
            txtCreator.setText(course.getCreator());
        }

        txtId.setEditable(false);
        boolean isEditable = (mode == DialogMode.ADD || mode == DialogMode.EDIT);
        txtCode.setEditable(isEditable);
        txtName.setEditable(isEditable);
        txtFee.setEditable(isEditable);
        txtDuration.setEditable(isEditable);
        txtDescription.setEditable(isEditable);
        txtCreator.setEditable(isEditable);

        btnSave.setVisible(isEditable);
        btnReset.setVisible(mode == DialogMode.ADD);

        switch (mode) {
            case VIEW:
                setTitle(GuiConfig.VIEW_DIALOG_TITLE);
                break;
            case ADD:
                setTitle(GuiConfig.ADD_DIALOG_TITLE);
                onReset(null);
                break;
            case EDIT:
                setTitle(GuiConfig.EDIT_DIALOG_TITLE);
                break;
        }
    }

    public void onSave(ActionEvent e) {
        try {
            Long id = txtId.getText().isEmpty() ? null : Long.parseLong(txtId.getText());
            String code = txtCode.getText();
            if (code.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, GuiConfig.ERR_CODE_EMPTY, GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
                return;
            }
            String name = txtName.getText();
            Double fee = Double.parseDouble(txtFee.getText());
            Integer duration = Integer.parseInt(txtDuration.getText());
            String description = txtDescription.getText();
            String creator = txtCreator.getText();

            this.resultCourse = new Course(id, code, name, fee, duration, description, creator);
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, GuiConfig.ERR_INVALID_NUMBER, GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
        }
    }

    public void onReset(ActionEvent e) {
        txtCode.setText("");
        txtName.setText("");
        txtFee.setText("");
        txtDuration.setText("");
        txtDescription.setText("");
        txtCreator.setText("");
    }

    public static Course showDialog(Frame owner, DialogMode mode, Course course) {
        CourseDetailDialog dialog = new CourseDetailDialog(owner, mode, course);
        dialog.setVisible(true);
        return dialog.resultCourse;
    }

    public JTextField getTxtId() { return txtId; }
    public void setTxtId(JTextField txtId) { this.txtId = txtId; }
    public JTextField getTxtCode() { return txtCode; }
    public void setTxtCode(JTextField txtCode) { this.txtCode = txtCode; }
    public JTextField getTxtName() { return txtName; }
    public void setTxtName(JTextField txtName) { this.txtName = txtName; }
    public JTextField getTxtFee() { return txtFee; }
    public void setTxtFee(JTextField txtFee) { this.txtFee = txtFee; }
    public JTextField getTxtDuration() { return txtDuration; }
    public void setTxtDuration(JTextField txtDuration) { this.txtDuration = txtDuration; }
    public JTextField getTxtDescription() { return txtDescription; }
    public void setTxtDescription(JTextField txtDescription) { this.txtDescription = txtDescription; }
    public JTextField getTxtCreator() { return txtCreator; }
    public void setTxtCreator(JTextField txtCreator) { this.txtCreator = txtCreator; }
    public JButton getBtnSave() { return btnSave; }
    public void setBtnSave(JButton btnSave) { this.btnSave = btnSave; }
    public JButton getBtnCancel() { return btnCancel; }
    public void setBtnCancel(JButton btnCancel) { this.btnCancel = btnCancel; }
    public JButton getBtnReset() { return btnReset; }
    public void setBtnReset(JButton btnReset) { this.btnReset = btnReset; }
}