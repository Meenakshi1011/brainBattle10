package com.quizApp.question_service.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class QuestionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String quizId;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private  String text;


    @ElementCollection
    private List<String> options;

    private String correct_answer;

    private int order_index;

}
