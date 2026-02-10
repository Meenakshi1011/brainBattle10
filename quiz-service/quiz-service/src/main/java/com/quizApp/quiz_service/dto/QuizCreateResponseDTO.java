package com.quizApp.quiz_service.dto;


import lombok.Data;
@Data
public class QuizCreateResponseDTO {
    private String message;
    private String quizLink;
    private String code;
}
