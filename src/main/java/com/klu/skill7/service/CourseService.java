package com.klu.skill7.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.skill7.entity.Course;
import com.klu.skill7.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    // Add course
    public Course addCourse(Course c) {
        return repo.save(c);
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // Get course by ID
    public Optional<Course> getCourse(int id) {
        return repo.findById(id);
    }

    // Update course
    public Course updateCourse(Course c) {
        return repo.save(c);
    }

    // Delete course
    public void deleteCourse(int id) {
        repo.deleteById(id);
    }

    // Search by title
    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }
}