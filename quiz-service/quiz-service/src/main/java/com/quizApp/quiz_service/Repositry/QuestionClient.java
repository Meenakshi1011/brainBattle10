package com.quizApp.quiz_service.Repositry;


import com.quizApp.quiz_service.dto.QuestionDTO;
import com.quizApp.quiz_service.dto.QuestionDisplayDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name = "question-service")
public interface QuestionClient {

    @PostMapping("/questions")
    QuestionDisplayDTO createQuestion(@RequestBody QuestionDTO question);

    @GetMapping("/questions/quiz/{quizId}")
    List<QuestionDisplayDTO> getQuestionsByQuizId(@PathVariable String quizId);
}


