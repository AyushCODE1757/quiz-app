package com.aayush.question_service.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionWrapper {
    Integer id;
    String option1;
    String option2;
    String option3;
    String option4;
    String questionTitle;
}
