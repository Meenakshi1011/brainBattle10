package com.quizApp.score_service.Controller;


import com.quizApp.score_service.Service.ScoreService;
import com.quizApp.score_service.dto.DashBoardDTO;
import com.quizApp.score_service.dto.SubmissionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("score")
@RestController

public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @PostMapping("/result")
    public ResponseEntity<?> getScore(@RequestBody SubmissionDTO submissionDTO ){
        return scoreService.getScore(submissionDTO);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<List<DashBoardDTO>> getDashBoard()
    {
        return ResponseEntity.ok(scoreService.getDashBoard());
    }
}
