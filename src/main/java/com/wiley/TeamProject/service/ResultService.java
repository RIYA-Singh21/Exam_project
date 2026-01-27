package com.wiley.TeamProject.service;

import com.wiley.TeamProject.entity.StudentExamAttempt;
import java.util.List;

public interface ResultService {

    StudentExamAttempt getResult(Long studentId, Long examId);

    List<StudentExamAttempt> getResultsByStudent(Long studentId);
}
