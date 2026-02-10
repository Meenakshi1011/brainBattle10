package com.quizApp.question_service.Controller;

import com.quizApp.question_service.Model.QuestionModel;
import com.quizApp.question_service.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping
    public ResponseEntity<QuestionModel> createQuestion(@RequestBody QuestionModel question){
        return ResponseEntity.ok(questionService.createQuestion(question));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionModel> updateQuestion(
            @PathVariable int id, @RequestBody QuestionModel question){
        return ResponseEntity.ok(questionService.updateQuestion(question, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable int id){
        questionService.deleteQuestion(id);
        return ResponseEntity.ok("Deleted Successfully");
    }

    @GetMapping
    public List<QuestionModel> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/quiz/{quizId}")
    public List<QuestionModel> getByQuizId(@PathVariable String quizId){
        return questionService.getQuestionsByQuizId(quizId);
    }

    @GetMapping("/quiz/{quizId}/{id}")
    public QuestionModel getQuestion(@PathVariable String quizId, @PathVariable int id){
        return questionService.getQuestionByQuizIdAndId(quizId, id);
    }
}
