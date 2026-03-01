package com.aayush.quiz_service.repo;

import com.aayush.quiz_service.models.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepo extends JpaRepository<Quiz, Integer> {
}
