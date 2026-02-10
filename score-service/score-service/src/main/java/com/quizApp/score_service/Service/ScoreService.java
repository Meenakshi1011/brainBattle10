package com.quizApp.score_service.Service;

import com.quizApp.score_service.Model.ScoreModel;
import com.quizApp.score_service.Repositry.QuestionClient;
import com.quizApp.score_service.Repositry.ScoreRepo;
import com.quizApp.score_service.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScoreService {

    @Autowired
    private ScoreRepo scoreRepo;

    @Autowired
    private QuestionClient questionClient;

    public ResponseEntity<?> getScore(SubmissionDTO submissionDTO) {

        String quizId = submissionDTO.getQuizId();
        List<ResponsesDTO> userResponses = submissionDTO.getResponses();

        // Fetch all questions for this quiz
        List<FetchAnswersDTO> quizQuestions = questionClient.findByQuizId(quizId);

        if (quizQuestions == null || quizQuestions.isEmpty()) {
            return ResponseEntity.badRequest().body("No quiz present with id: " + quizId);
        }

        int totalQuestions = quizQuestions.size();
        int totalCorrectAnswer = 0;
        List<DisplayAnswersDTO> displayList = new ArrayList<>();

        // Loop through each user response
        for (ResponsesDTO res : userResponses) {

            String questionText = res.getQuestion();
            String userAnswer = res.getResponse();

            // Find the matching question by text
            FetchAnswersDTO question = quizQuestions.stream()
                    .filter(q -> q.getText().equalsIgnoreCase(questionText))
                    .findFirst()
                    .orElse(null);

            if (question == null) continue; // skip if not found

            DisplayAnswersDTO displayDTO = new DisplayAnswersDTO();
            displayDTO.setId(question.getId());
            displayDTO.setText(question.getText());
            displayDTO.setOptions(question.getOptions());
            displayDTO.setResponse(userAnswer);

            // Check correctness
            boolean isCorrect = question.getCorrect_answer().equalsIgnoreCase(userAnswer);
            displayDTO.setCorrect(isCorrect); // Lombok generates this setter

            if (!isCorrect) {
                displayDTO.setCorrect_answer(question.getCorrect_answer());
            } else {
                totalCorrectAnswer++;
            }

            displayList.add(displayDTO);
        }

        // Save score in DB
        ScoreModel model = new ScoreModel();
        model.setUserName(submissionDTO.getUserName());
        model.setTotalQuestions(totalQuestions);
        model.setTotalCorrectAnswer(totalCorrectAnswer);
        model.setQuizId(quizId);
        model.setQuizName(submissionDTO.getQuizName());
        model.setPercentage((int) (((double) totalCorrectAnswer / totalQuestions) * 100));
        scoreRepo.save(model);

        // Prepare response for frontend
        ScoreResponseDTO result = new ScoreResponseDTO();
        result.setTotalQuestions(totalQuestions);
        result.setTotalCorrectAnswer(totalCorrectAnswer);
        result.setPercentage(model.getPercentage());
        result.setQuestions(displayList);

        return ResponseEntity.ok(result);
    }

    public List<DashBoardDTO> getDashBoard()
    {

        List<String> quizIds = scoreRepo.findDistinctQuizId();
        List<DashBoardDTO> dashboardList = new ArrayList<>();


        for(String quizId : quizIds) {
            DashBoardDTO dto = new DashBoardDTO();
            int totalParticipants = scoreRepo.countByQuizId(quizId);
            ScoreModel topScore = scoreRepo.findTopByQuizIdOrderByPercentageDesc(quizId);

            dto.setQuizId(quizId);
            dto.setQuizName(topScore.getQuizName());
            dto.setTotalParticipants(totalParticipants);
            dto.setHighestScore(topScore.getPercentage());
            dto.setParticipantName(topScore.getUserName());

            dashboardList.add(dto);
        }
        return  dashboardList;
    }
}
