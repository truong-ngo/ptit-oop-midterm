package vn.truongngo.ptit.oop.midterm;

import vn.truongngo.ptit.oop.midterm.presentation.layer.CourseListFrame;
import javax.swing.SwingUtilities;

public class Application {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CourseListFrame mainFrame = new CourseListFrame();
            mainFrame.setVisible(true);
        });
    }
}