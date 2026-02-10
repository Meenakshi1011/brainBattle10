package com.quizApp.question_service.Service;

import com.quizApp.question_service.Model.QuestionModel;
import com.quizApp.question_service.Repositry.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo questionRepo;

    public QuestionModel createQuestion(QuestionModel question){

        return questionRepo.save(question);
    }

    public QuestionModel updateQuestion(QuestionModel question, int id){
        QuestionModel existing = questionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        question.setId(id);
        return questionRepo.save(question);
    }

    public void deleteQuestion(int id){

        questionRepo.deleteById(id);
    }

    public List<QuestionModel> getAllQuestions(){

        return questionRepo.findAll();
    }

    public List<QuestionModel> getQuestionsByQuizId(String quizId){
        return questionRepo.findByQuizId(quizId);
    }



    public QuestionModel getQuestionByQuizIdAndId(String quizId, int id){
        return questionRepo.findByQuizIdAndId(quizId, id);
    }
}
