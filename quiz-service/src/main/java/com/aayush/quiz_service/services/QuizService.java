package com.aayush.quiz_service.services;

import com.aayush.quiz_service.feign.QuizInterface;
import com.aayush.quiz_service.models.Quiz;
import com.aayush.quiz_service.models.Response;
import com.aayush.quiz_service.models.dto.QuestionWrapper;
import com.aayush.quiz_service.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {
    @Autowired
    private QuizRepo quizRepo;
    @Autowired
    private QuizInterface quizInterface;
    public ResponseEntity<String> createQuiz(String categoryName, int numQuestions, String title) {

        List<Integer> questions = quizInterface.getQuestionsForQuiz(categoryName, numQuestions).getBody();
        if (questions!=null){
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setCategory(categoryName);
            quiz.setQuestions(questions);
            try{
                quizRepo.save(quiz);
                return new ResponseEntity<>("success", HttpStatus.CREATED);
            } catch (Exception e){
                e.printStackTrace();
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        else {
            return new ResponseEntity<>("Category Not found", HttpStatus.NOT_FOUND);
        }
    }


    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        Quiz quiz = quizRepo.findById(id).orElse(null);
        if (quiz != null){
            List<Integer>questionIds = quiz.getQuestions();
            List<QuestionWrapper>questionsForUsers = quizInterface.getQuestionsFromId(questionIds).getBody();

            return new ResponseEntity<>(questionsForUsers, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Integer> calculateResult(int id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        return score;

    }
}
