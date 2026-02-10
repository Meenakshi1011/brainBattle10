package com.quizApp.quiz_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuizCreateDTO {


    private String title;
    private List<QuestionDTO> questions;
    private int timer; //for the whole test
}
