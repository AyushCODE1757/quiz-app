package com.aayush.question_service.services;

import com.aayush.question_service.models.Question;
import com.aayush.question_service.models.Response;
import com.aayush.question_service.models.dto.QuestionWrapper;
import com.aayush.question_service.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepo questionRepo;
    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return  new ResponseEntity<>(questionRepo.findAll(),HttpStatus.OK);
        } catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String topic) {
        List<Question> questions = questionRepo.findByCategory(topic).orElse(null);
        if (questions == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try{

        questionRepo.save(question);
        return new ResponseEntity("success", HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>("failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<String> remove(int id) {
        Question question = questionRepo.findById(id).orElse(null);
        if (question == null){
            return new ResponseEntity<>("fail", HttpStatus.NOT_FOUND);
        }
        questionRepo.delete(question);
        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, int numQuestions) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(categoryName, numQuestions).orElse(null);
        if(questions != null)return new ResponseEntity<>(questions, HttpStatus.OK);
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionIds) {
        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        for (Integer questionId : questionIds) {
            Question question = questionRepo.findById(questionId).orElse(null);
            if(question != null){
                questionWrappers.add(new QuestionWrapper(question.getId(), question.getOption1(), question.getOption2(), question.getOption3(), question.getOption4(), question.getQuestionTitle()));
            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int score = 0;
        for (Response response : responses) {
            Question question = questionRepo.findById(response.getId()).orElse(null);
            if(question != null){
                if(response.getResponse().equals(question.getRightAnswer())){
                    score ++;
                }
            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        }
        return new ResponseEntity<>(score, HttpStatus.OK);
    }
}
