package com.aayush.quizapp.services;

import com.aayush.quizapp.models.Question;
import com.aayush.quizapp.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
}
