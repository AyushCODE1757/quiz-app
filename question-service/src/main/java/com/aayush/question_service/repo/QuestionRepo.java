package com.aayush.question_service.repo;

import com.aayush.question_service.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    public Optional<List<Question>> findByCategory(String topic);
    @Query(value = "SELECT q.id FROM question q WHERE q.category=:category ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
    public Optional<List<Integer>> findRandomQuestionsByCategory(String category, int numQ);
}
