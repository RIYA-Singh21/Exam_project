package com.wiley.TeamProject.dto;

import lombok.Data;
import java.util.List;

@Data
public class ExamSubmissionDTO {
    private Long studentId;
    private List<AnswerDTO> answers;
}
