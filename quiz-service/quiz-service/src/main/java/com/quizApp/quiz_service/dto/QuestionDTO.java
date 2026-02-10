package com.quizApp.quiz_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionDTO {

    private String quizId;
    private String type;
    private String text;
    private List<String> options;
    private String correct_answer;

}
