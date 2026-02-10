package com.quizApp.quiz_service.Repositry;


import com.quizApp.quiz_service.Model.QuizModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepo extends JpaRepository<QuizModel,String> {


    QuizModel findByQuizId(String quizId);
}
