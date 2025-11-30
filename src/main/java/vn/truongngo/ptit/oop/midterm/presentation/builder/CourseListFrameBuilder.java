package vn.truongngo.ptit.oop.midterm.presentation.builder;

import vn.truongngo.ptit.oop.midterm.domain.Course;
import vn.truongngo.ptit.oop.midterm.presentation.layer.CourseListFrame;
import vn.truongngo.ptit.oop.midterm.presentation.config.CourseTableColumn;
import vn.truongngo.ptit.oop.midterm.presentation.config.GuiConfig;
import vn.truongngo.ptit.oop.midterm.presentation.table.ActionCellEditor;
import vn.truongngo.ptit.oop.midterm.presentation.table.ActionCellRenderer;
import vn.truongngo.ptit.oop.midterm.presentation.table.CourseTableModel;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.TableColumn;
import java.awt.*;

public class CourseListFrameBuilder {

    private final CourseListFrame frame;

    public CourseListFrameBuilder(CourseListFrame frame) {
        this.frame = frame;
    }

    public void build() {
        frame.setTitle(GuiConfig.MAIN_WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(GuiConfig.MAIN_WINDOW_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(GuiConfig.LAYOUT_GAP, GuiConfig.LAYOUT_GAP));

        frame.add(createSearchPanel(), BorderLayout.NORTH);
        frame.add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createSearchPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 5));
        mainPanel.setBorder(new TitledBorder(GuiConfig.SEARCH_PANEL_TITLE));

        JPanel searchFormPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = GuiConfig.LABEL_INSETS;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        searchFormPanel.add(new JLabel(GuiConfig.LABEL_NAME), gbc);
        gbc.gridx = 1;
        JTextField txtNameFilter = new JTextField(15);
        frame.setTxtNameFilter(txtNameFilter);
        searchFormPanel.add(txtNameFilter, gbc);

        gbc.gridx = 2;
        searchFormPanel.add(new JLabel(GuiConfig.LABEL_CODE), gbc);
        gbc.gridx = 3;
        JTextField txtCodeFilter = new JTextField(15);
        frame.setTxtCodeFilter(txtCodeFilter);
        searchFormPanel.add(txtCodeFilter, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        searchFormPanel.add(new JLabel(GuiConfig.LABEL_FEE_FROM), gbc);
        gbc.gridx = 1;
        JTextField txtMinFeeFilter = new JTextField(15);
        frame.setTxtMinFeeFilter(txtMinFeeFilter);
        searchFormPanel.add(txtMinFeeFilter, gbc);

        gbc.gridx = 2;
        searchFormPanel.add(new JLabel(GuiConfig.LABEL_FEE_TO), gbc);
        gbc.gridx = 3;
        JTextField txtMaxFeeFilter = new JTextField(15);
        frame.setTxtMaxFeeFilter(txtMaxFeeFilter);
        searchFormPanel.add(txtMaxFeeFilter, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel searchButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnSearch = new JButton(GuiConfig.BUTTON_SEARCH);
        JButton btnClearSearch = new JButton(GuiConfig.BUTTON_CLEAR_FILTER);
        btnSearch.addActionListener(e -> frame.handleSearch());
        btnClearSearch.addActionListener(e -> frame.handleClearSearch());
        searchButtonPanel.add(btnSearch);
        searchButtonPanel.add(btnClearSearch);
        searchFormPanel.add(searchButtonPanel, gbc);

        JPanel addNewPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAddNew = new JButton(GuiConfig.BUTTON_ADD_NEW);
        btnAddNew.addActionListener(e -> frame.handleAdd());
        addNewPanel.add(btnAddNew);

        mainPanel.add(searchFormPanel, BorderLayout.CENTER);
        mainPanel.add(addNewPanel, BorderLayout.EAST);

        return mainPanel;
    }

    private JScrollPane createTablePanel() {
        CourseTableModel tableModel = new CourseTableModel();
        frame.setTableModel(tableModel);

        JTable tblCourses = new JTable(tableModel);
        tblCourses.setRowHeight(GuiConfig.TABLE_ROW_HEIGHT);
        
        tblCourses.getColumnModel().getColumn(CourseTableColumn.ID.ordinal()).setMaxWidth(GuiConfig.TABLE_ID_COLUMN_WIDTH);
        frame.setTblCourses(tblCourses);

        TableColumn actionColumn = tblCourses.getColumnModel().getColumn(CourseTableColumn.ACTION.ordinal());
        actionColumn.setCellRenderer(new ActionCellRenderer());
        ActionCellEditor actionEditor = new ActionCellEditor(tblCourses);
        actionColumn.setCellEditor(actionEditor);

        actionColumn.setMinWidth(GuiConfig.TABLE_ACTION_COLUMN_MIN_WIDTH);
        actionColumn.setPreferredWidth(GuiConfig.TABLE_ACTION_COLUMN_MIN_WIDTH);

        actionEditor.addActionListener(e -> {
            JTable table = (JTable) e.getSource();
            int row = table.convertRowIndexToModel(table.getEditingRow());

            if (row == -1) {
                return;
            }

            String action = e.getActionCommand();
            Course course = frame.getTableModel().getCourseAt(row);
            
            switch (action) {
                case GuiConfig.BUTTON_VIEW:
                    frame.handleView(course);
                    break;
                case GuiConfig.BUTTON_EDIT:
                    frame.handleEdit(row, course);
                    break;
                case GuiConfig.BUTTON_DELETE:
                    frame.handleDelete(row, course.getId());
                    break;
            }
        });

        return new JScrollPane(tblCourses);
    }
}