package com.project.service;

import com.project.model.Course;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CourseService {
    List<Course> findAll(String keyword);
    void save(Course course);
    Course findById(Long id);
    void update(Course course);
    void delete(Long id);
}
