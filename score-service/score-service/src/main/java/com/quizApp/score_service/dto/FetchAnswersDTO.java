package com.quizApp.score_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class FetchAnswersDTO {

    private  String quizId;
    private int id;
    private  String text;
    private List<String> options;
    private String correct_answer;
}
