package com.quizApp.quiz_service.Controller;


import com.quizApp.quiz_service.Model.QuizModel;
import com.quizApp.quiz_service.Service.QuizService;
import com.quizApp.quiz_service.dto.QuizCreateDTO;
import com.quizApp.quiz_service.dto.QuizCreateResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    //create quiz

    @PostMapping("/createQuiz")
    public ResponseEntity<QuizCreateResponseDTO> createQuiz(@RequestBody QuizCreateDTO dto){
        QuizCreateResponseDTO saved = quizService.createQuiz(dto);
        return ResponseEntity.ok(saved);
    }


    //fetch all quiz based on quizId
    @GetMapping("/test/portal/{quizId}")
    public ResponseEntity<?>  fetchQuiz(@PathVariable String quizId){

        return quizService.fetchQuiz(quizId);
    }

    //fetch all quiz
    @GetMapping("/all")
    public List<?> fetchAllQuiz(){

        return quizService.fetchAllQuiz();
    }


}
