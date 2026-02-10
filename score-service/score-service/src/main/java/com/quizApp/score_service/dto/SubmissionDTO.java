package com.quizApp.score_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class SubmissionDTO {

    private String quizId;
    private String quizName;
    private String userName;
    private List<ResponsesDTO> responses;
}
