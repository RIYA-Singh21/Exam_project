package com.wiley.TeamProject.service;


import com.wiley.TeamProject.entity.Course;
import com.wiley.TeamProject.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repo;

    public CourseServiceImpl(CourseRepository repo) {
        this.repo = repo;
    }

    public Course createCourse(Course course) {
        repo.findByCourseCode(course.getCourseCode())
                .ifPresent(c -> { throw new RuntimeException("Course exists"); });

        course.setStatus("ACTIVE");
        course.setCreatedAt(LocalDateTime.now());
        return repo.save(course);
    }

    public List<Course> getActiveCourses() {
        return repo.findByStatus("ACTIVE");
    }

    public void disableCourse(Long id) {
        Course c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
        c.setStatus("INACTIVE");
        repo.save(c);
    }

    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

    public Course updateCourse(Long id, Course newCourse) {
        Course existing = repo.findById(id).orElseThrow();
        existing.setCourseName(newCourse.getCourseName());
        existing.setCourseLevel(newCourse.getCourseLevel());
        existing.setDurationMonths(newCourse.getDurationMonths());
        return repo.save(existing);
    }

    public long getTotalActiveCourses() {
        return repo.countByStatus("ACTIVE");
    }


}
