package vn.truongngo.ptit.oop.midterm.presentation.layer;

import vn.truongngo.ptit.oop.midterm.domain.Course;
import vn.truongngo.ptit.oop.midterm.exception.CourseNotFoundException;
import vn.truongngo.ptit.oop.midterm.persistence.specification.Criteria;
import vn.truongngo.ptit.oop.midterm.persistence.specification.CriteriaBuilder;
import vn.truongngo.ptit.oop.midterm.service.CourseService;
import vn.truongngo.ptit.oop.midterm.presentation.builder.CourseListFrameBuilder;
import vn.truongngo.ptit.oop.midterm.presentation.config.GuiConfig;
import vn.truongngo.ptit.oop.midterm.presentation.table.CourseTableModel;
import vn.truongngo.ptit.oop.midterm.utils.Utils;

import javax.swing.*;
import java.util.List;

public class CourseListFrame extends JFrame {

    private final CourseService courseService;
    private JTable tblCourses;
    private CourseTableModel tableModel;

    private JTextField txtNameFilter;
    private JTextField txtCodeFilter;
    private JTextField txtMinFeeFilter;
    private JTextField txtMaxFeeFilter;

    public CourseListFrame() {
        this.courseService = CourseService.getInstance();
        new CourseListFrameBuilder(this).build();
        loadData();
    }

    private void loadData() {
        List<Course> courses = courseService.findAll();
        tableModel.setCourses(courses);
    }

    public void handleSearch() {
        String name = txtNameFilter.getText();
        String code = txtCodeFilter.getText();
        String minFeeText = txtMinFeeFilter.getText();
        String maxFeeText = txtMaxFeeFilter.getText();

        if (name.trim().isEmpty() && code.trim().isEmpty() && minFeeText.trim().isEmpty() && maxFeeText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập ít nhất một tiêu chí tìm kiếm.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Double minFee = Utils.parseDoubleOrNull(minFeeText);
        Double maxFee = Utils.parseDoubleOrNull(maxFeeText);

        List<Criteria> criteria = CriteriaBuilder.builder()
            .where("name").contains(name)
            .where("code").isEqualTo(code)
            .where("fee").isGreaterThanOrEqualTo(minFee)
            .where("fee").isLessThanOrEqualTo(maxFee)
            .build();

        List<Course> results = courseService.search(criteria);
        tableModel.setCourses(results);
    }

    public void handleClearSearch() {
        txtNameFilter.setText("");
        txtCodeFilter.setText("");
        txtMinFeeFilter.setText("");
        txtMaxFeeFilter.setText("");
        loadData();
    }

    public void handleAdd() {
        Course result = CourseDetailDialog.showDialog(this, CourseDetailDialog.DialogMode.ADD, null);
        if (result != null) {
            try {
                courseService.insert(result);
                JOptionPane.showMessageDialog(this, GuiConfig.MSG_ADD_SUCCESS);
                handleClearSearch();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, GuiConfig.ERR_GENERIC_ADD + ex.getMessage(), GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void handleView(Course course) {
        Course latestCourse = courseService.view(course.getId());
        if (latestCourse != null) {
            CourseDetailDialog.showDialog(this, CourseDetailDialog.DialogMode.VIEW, latestCourse);
        } else {
            JOptionPane.showMessageDialog(this, GuiConfig.ERR_STALE_DATA, GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
            loadData();
        }
    }

    public void handleEdit(int row, Course courseToEdit) {
        Course latestCourse = courseService.view(courseToEdit.getId());
        if (latestCourse == null) {
            JOptionPane.showMessageDialog(this, GuiConfig.ERR_STALE_DATA, GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
            loadData();
            return;
        }

        Course result = CourseDetailDialog.showDialog(this, CourseDetailDialog.DialogMode.EDIT, latestCourse);
        if (result != null) {
            try {
                courseService.update(result);
                JOptionPane.showMessageDialog(this, GuiConfig.MSG_UPDATE_SUCCESS);
                handleClearSearch();
            } catch (CourseNotFoundException ex) {
                JOptionPane.showMessageDialog(this, GuiConfig.ERR_UPDATE_NOT_FOUND, GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
                loadData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, GuiConfig.ERR_GENERIC_UPDATE + ex.getMessage(), GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void handleDelete(int row, Long courseId) {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                GuiConfig.MSG_CONFIRM_DELETE + " (Id: " + courseId + ")?",
                GuiConfig.CONFIRM_DIALOG_TITLE,
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                courseService.delete(courseId);
                JOptionPane.showMessageDialog(this, GuiConfig.MSG_DELETE_SUCCESS);
                handleClearSearch();
            } catch (CourseNotFoundException ex) {
                JOptionPane.showMessageDialog(this, GuiConfig.ERR_DELETE_NOT_FOUND, GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
                loadData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, GuiConfig.ERR_GENERIC_DELETE + ex.getMessage(), GuiConfig.ERROR_DIALOG_TITLE, JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public JTable getTblCourses() { return tblCourses; }
    public void setTblCourses(JTable tblCourses) { this.tblCourses = tblCourses; }
    public CourseTableModel getTableModel() { return tableModel; }
    public void setTableModel(CourseTableModel tableModel) { this.tableModel = tableModel; }
    public void setTxtNameFilter(JTextField txtNameFilter) { this.txtNameFilter = txtNameFilter; }
    public void setTxtCodeFilter(JTextField txtCodeFilter) { this.txtCodeFilter = txtCodeFilter; }
    public void setTxtMinFeeFilter(JTextField txtMinFeeFilter) { this.txtMinFeeFilter = txtMinFeeFilter; }
    public void setTxtMaxFeeFilter(JTextField txtMaxFeeFilter) { this.txtMaxFeeFilter = txtMaxFeeFilter; }
}