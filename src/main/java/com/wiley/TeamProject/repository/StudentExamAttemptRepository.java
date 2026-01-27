package com.wiley.TeamProject.repository;

import com.wiley.TeamProject.entity.StudentExamAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentExamAttemptRepository
        extends JpaRepository<StudentExamAttempt, Long> {

    boolean existsByStudentIdAndExamId(Long studentId, Long examId);

    Optional<StudentExamAttempt> findByStudentIdAndExamId(Long studentId, Long examId);

    List<StudentExamAttempt> findByStudentId(Long studentId);
}
