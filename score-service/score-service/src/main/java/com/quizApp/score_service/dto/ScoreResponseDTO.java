package com.quizApp.score_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class ScoreResponseDTO {

    private int totalQuestions;
    private int totalCorrectAnswer;
    private int percentage;

    private List<DisplayAnswersDTO> questions;



}
