package com.quizApp.score_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class DisplayAnswersDTO {

    private  String quizId;
    private int id;
    private  String text;
    private List<String> options;
    private  String response;
    private  boolean isCorrect ;
    private String correct_answer;

}
