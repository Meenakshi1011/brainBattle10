package com.quizApp.score_service.Repositry;

import com.quizApp.score_service.Model.ScoreModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScoreRepo extends JpaRepository<ScoreModel,Integer> {


    int countByQuizId(String quizId);

    // for each quiz

    @Query("SELECT DISTINCT s.quizId FROM ScoreModel s")
    List<String> findDistinctQuizId();

    ScoreModel findTopByQuizIdOrderByPercentageDesc(String quizId);




}
