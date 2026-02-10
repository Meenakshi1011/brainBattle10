package com.quizApp.quiz_service.Model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;

import java.util.List;

@Data
@Entity
public class QuizModel {


    @Id
    private String quizId;

    private  String title;

    @ElementCollection
    private List<Integer> questionIds;

    private int timer; //for the whole test
    private String quizLink;
    private String code;

}
