package com.quizApp.score_service.dto;

import lombok.Data;
@Data
public class DashBoardDTO {

    private String quizId;
    private String quizName;
    private int totalParticipants;
    private int highestScore;
    private String participantName;
}