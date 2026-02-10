package com.quizApp.score_service.Repositry;

import com.quizApp.score_service.dto.DisplayAnswersDTO;
import com.quizApp.score_service.dto.FetchAnswersDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name  = "question-service")
public interface QuestionClient {


    @GetMapping("questions/quiz/{quizId}")
    List<FetchAnswersDTO> findByQuizId(@PathVariable String quizId);

}
