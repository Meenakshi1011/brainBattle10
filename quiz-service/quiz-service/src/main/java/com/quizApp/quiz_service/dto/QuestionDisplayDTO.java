package com.quizApp.quiz_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionDisplayDTO {

    private int id;
    private  String text;
    private List<String> options;

}
