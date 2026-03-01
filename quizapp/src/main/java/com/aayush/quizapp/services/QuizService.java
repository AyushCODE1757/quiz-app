package com.aayush.quizapp.services;

import com.aayush.quizapp.models.Question;
import com.aayush.quizapp.models.Quiz;
import com.aayush.quizapp.models.Response;
import com.aayush.quizapp.models.dto.QuestionWrapper;
import com.aayush.quizapp.repo.QuestionRepo;
import com.aayush.quizapp.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {
    @Autowired
    private QuizRepo quizRepo;
    @Autowired
    private QuestionRepo questionRepo;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQ).orElse(null);
        if (questions!=null){
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setCategory(category);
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
            List<Question>questions = quiz.getQuestions();
            List<QuestionWrapper> questionsForUsers = new ArrayList<>();
            for (Question question : questions) {
                questionsForUsers.add(new QuestionWrapper(question.getId(), question.getOption1(), question.getOption2(), question.getOption3(), question.getOption4(), question.getQuestionTitle()));
            }
            return new ResponseEntity<>(questionsForUsers, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Integer> calculateResult(int id, List<Response> responses) {
        Quiz quiz = quizRepo.findById(id).orElse(null);
        if (quiz != null){
            List<Question> questions = quiz.getQuestions();
            int score = 0;
            int i = 0;
            for (Response response : responses) {
                if(response.getResponse().equals(questions.get(i).getRightAnswer())){
                    score ++;
                }
                i++;
            }
            return new ResponseEntity<>(score, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
