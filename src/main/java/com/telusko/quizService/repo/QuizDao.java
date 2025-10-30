package com.telusko.quizService.repo;

import com.telusko.quizService.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer> {
    Optional<Quiz> findAllById(Integer id);
}
