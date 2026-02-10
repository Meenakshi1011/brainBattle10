package com.quizApp.quiz_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuizDisplayDTO {
    private String title;
    private int timer;
    private List<QuestionDisplayDTO> questions;
}
