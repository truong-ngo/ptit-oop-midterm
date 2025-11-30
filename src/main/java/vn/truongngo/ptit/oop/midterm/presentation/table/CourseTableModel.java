package vn.truongngo.ptit.oop.midterm.presentation.table;

import vn.truongngo.ptit.oop.midterm.domain.Course;
import vn.truongngo.ptit.oop.midterm.presentation.config.CourseTableColumn;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class CourseTableModel extends AbstractTableModel {

    private final List<Course> courses;
    private final CourseTableColumn[] columns = CourseTableColumn.values();

    public CourseTableModel() {
        this.courses = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return courses.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int columnIndex) {
        return columns[columnIndex].getHeader();
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columns[columnIndex].getType();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Course course = courses.get(rowIndex);
        return columns[columnIndex].getValue(course);
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columns[columnIndex] == CourseTableColumn.ACTION;
    }

    public void setCourses(List<Course> courses) {
        this.courses.clear();
        this.courses.addAll(courses);
        fireTableDataChanged();
    }

    public void addCourse(Course course) {
        courses.add(course);
        fireTableRowsInserted(courses.size() - 1, courses.size() - 1);
    }

    public void updateCourse(int row, Course course) {
        courses.set(row, course);
        fireTableRowsUpdated(row, row);
    }

    public void removeCourse(int row) {
        courses.remove(row);
        fireTableRowsDeleted(row, row);
    }

    public Course getCourseAt(int row) {
        return courses.get(row);
    }
}