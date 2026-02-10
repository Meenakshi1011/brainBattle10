package com.quizApp.question_service.Repositry;

import com.quizApp.question_service.Model.QuestionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface QuestionRepo extends JpaRepository<QuestionModel,Integer> {



    List<QuestionModel> findByQuizId(String quizId);

    QuestionModel findByQuizIdAndId(String quizId,int id);
}
