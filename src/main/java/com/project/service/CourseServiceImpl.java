package com.project.service;

import com.project.model.Course;
import com.project.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseServiceImpl implements CourseService {
    private CourseRepository repo;

    public CourseServiceImpl(CourseRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Course> findAll(String keyword) {
        return repo.findAll().stream()
                .filter(course -> keyword == null ||
                        course.getCourseName().toLowerCase().contains(keyword.toLowerCase()) ||
                        course.getInstructor().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    @Override
    public void save(Course course) {
        repo.save(course);
    }

    @Override
    public Course findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public void update(Course course) {
        repo.update(course);
    }

    @Override
    public void delete(Long id) {
        repo.delete(id);
    }
}
