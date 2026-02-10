package com.quizApp.score_service.Model;

import com.quizApp.score_service.Repositry.QuestionClient;
import com.quizApp.score_service.dto.DisplayAnswersDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

@Entity
@Data

public class ScoreModel {

    @Id
    @GeneratedValue()
    private int id;


    private String userName;


    private String quizId;
    private String quizName;
    private int totalQuestions;
    private int totalCorrectAnswer;
    private int percentage;


}
