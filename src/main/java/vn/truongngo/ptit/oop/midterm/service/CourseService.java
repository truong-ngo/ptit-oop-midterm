package vn.truongngo.ptit.oop.midterm.service;

import vn.truongngo.ptit.oop.midterm.domain.Course;
import vn.truongngo.ptit.oop.midterm.exception.CourseNotFoundException; // Import exception mới
import vn.truongngo.ptit.oop.midterm.persistence.repository.BaseRepository;
import vn.truongngo.ptit.oop.midterm.persistence.specification.Criteria;

import java.util.List;

public class CourseService {

    private static CourseService instance;

    private final BaseRepository<Course, Long> courseRepository = new BaseRepository<>(Course.class);

    private CourseService() {}

    public static CourseService getInstance() {
        if (instance == null) instance = new CourseService();
        return instance;
    }

    public Course insert(Course course) {
        return courseRepository.insert(course);
    }

    public void update(Course course) {
        boolean exist = courseRepository.existsById(course.getId());
        if (!exist) {
            throw new CourseNotFoundException("Không thể cập nhật. Khóa học với Id " + course.getId() + " không tồn tại.");
        }
        courseRepository.update(course);
    }

    public Course view(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        boolean exist = courseRepository.deleteById(id);
        if (!exist) {
            throw new CourseNotFoundException("Không thể xóa. Khóa học với Id " + id + " không tồn tại.");
        }
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public List<Course> search(List<Criteria> criteria) {
        return courseRepository.search(criteria);
    }
}