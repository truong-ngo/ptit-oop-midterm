package vn.truongngo.ptit.oop.midterm.presentation.table;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionCellEditor extends DefaultCellEditor {

    private final ActionPanel panel;
    private Object editorValue;

    public ActionCellEditor(JTable table) {
        super(new JCheckBox());
        this.panel = new ActionPanel();

        this.panel.addActionListener(e -> {
            ActionEvent event = new ActionEvent(table, ActionEvent.ACTION_PERFORMED, e.getActionCommand());
            fireActionPerformed(event);
            fireEditingStopped();
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        if (isSelected) {
            panel.setBackground(table.getSelectionBackground());
        } else {
            panel.setBackground(table.getBackground());
        }
        
        this.editorValue = value;
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return editorValue;
    }

    public void addActionListener(ActionListener listener) {
        listenerList.add(ActionListener.class, listener);
    }

    protected void fireActionPerformed(ActionEvent e) {
        for (ActionListener listener : listenerList.getListeners(ActionListener.class)) {
            listener.actionPerformed(e);
        }
    }
}