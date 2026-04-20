package com.project.repository;

import com.project.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CourseRepository {
    private final Map<Long, Course> courses = new HashMap<>();
    Long nextId = 1L;
    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }
    public Course findById(Long id) {
        return courses.get(id);
    }
    public void save(Course course) {
        course.setId(nextId++);
        courses.put(course.getId(), course);
    }
    public void update(Course course) {
        if (course.getId() != null && courses.containsKey(course.getId())) {
            courses.put(course.getId(), course);
        }
    }
    public void delete(Long id) {
        courses.remove(id);
    }
}
