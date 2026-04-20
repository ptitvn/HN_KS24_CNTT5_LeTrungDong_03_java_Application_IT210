package hackkathon.example.service;


import hackkathon.example.model.dto.Course;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CourseService {
    private List<Course> courses = new ArrayList<>();
    private long nextId = 1;

    public List<Course> getAllCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        course.setId(nextId++);
        courses.add(course);
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateCourse(Course updatedCourse) {
        Course existing = findById(updatedCourse.getId());
        if (existing != null) {
            existing.setCourseName(updatedCourse.getCourseName());
            existing.setInstructor(updatedCourse.getInstructor());
            existing.setDuration(updatedCourse.getDuration());
            existing.setThumbnail(updatedCourse.getThumbnail());
        }
    }

    public void deleteCourse(Long id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
}
