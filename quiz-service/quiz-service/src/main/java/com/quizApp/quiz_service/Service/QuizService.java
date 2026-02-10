package com.quizApp.quiz_service.Service;


import com.quizApp.quiz_service.Model.QuizModel;
import com.quizApp.quiz_service.Repositry.QuestionClient;
import com.quizApp.quiz_service.Repositry.QuizRepo;
import com.quizApp.quiz_service.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class QuizService {

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    private QuestionClient questionClient;



    public String generateQuizCode() {

        return UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    public QuizCreateResponseDTO createQuiz(QuizCreateDTO dto) {

        long count = quizRepo.count();
        String newId = String.format("QUIZ%03d", count);

        //collect question and save to questionmodel and db

        List<Integer> questionIds = new ArrayList<>();

        for (QuestionDTO q :  dto.getQuestions()){
            q.setQuizId(newId);
            Integer questionId = questionClient.createQuestion(q).getId();
            questionIds.add(questionId);
        }

        QuizModel quiz = new QuizModel();
        quiz.setQuizId(newId);
        quiz.setTitle(dto.getTitle());
        quiz.setTimer(dto.getTimer());
        quiz.setQuestionIds(questionIds);


        String code = generateQuizCode();
        String quizLink = "http://localhost:5173/" + code;
        quiz.setCode(code);
        quiz.setQuizLink(quizLink);

        quizRepo.save(quiz);
        // Prepare clean response
        QuizCreateResponseDTO response = new QuizCreateResponseDTO();
        response.setMessage(" Quiz Created Successfully!");
        response.setQuizLink(quizLink);
        response.setCode(code);

        return response;
    }

    //MAIN CONCEPT -- DTO INSIDE DTO MODEL INSIDE DMODEL VICE VERSA BECOMES ERROR

    public ResponseEntity<?> fetchQuiz(String quizId) {

        QuizModel quizModel = quizRepo.findByQuizId(quizId);

        if (quizModel == null) {
            return ResponseEntity.badRequest().body("No quiz found with Id: " + quizId);
        }
        List<QuestionDisplayDTO> questions =
                questionClient.getQuestionsByQuizId(quizId);


        QuizDisplayDTO quizDisplayDTO = new QuizDisplayDTO();

        quizDisplayDTO.setTitle(quizModel.getTitle());
        quizDisplayDTO.setTimer(quizModel.getTimer());
        quizDisplayDTO.setQuestions(questions);

        return ResponseEntity.ok(quizDisplayDTO);



    }


    public List<?> fetchAllQuiz(){
        return quizRepo.findAll();
    }
}
