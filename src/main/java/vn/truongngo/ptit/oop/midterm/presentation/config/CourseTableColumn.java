package vn.truongngo.ptit.oop.midterm.presentation.config;

import vn.truongngo.ptit.oop.midterm.domain.Course;
import java.util.function.Function;

public enum CourseTableColumn {

    ID("Id", Long.class, Course::getId),
    CODE("Mã", String.class, Course::getCode),
    NAME("Tên Khóa Học", String.class, Course::getName),
    FEE("Học phí", Double.class, Course::getFee),
    DURATION("Thời lượng", Integer.class, Course::getDuration),
    ACTION("Hành động", Object.class, (course) -> null); // No data

    private final String header;
    private final Class<?> type;
    private final Function<Course, Object> valueExtractor;

    CourseTableColumn(String header, Class<?> type, Function<Course, Object> valueExtractor) {
        this.header = header;
        this.type = type;
        this.valueExtractor = valueExtractor;
    }

    public String getHeader() {
        return header;
    }

    public Class<?> getType() {
        return type;
    }

    public Object getValue(Course course) {
        return valueExtractor.apply(course);
    }
}