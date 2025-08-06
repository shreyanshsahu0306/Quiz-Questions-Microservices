package com.quiz.QuizService.Service;

import com.quiz.QuizService.Entity.Quiz;

import java.util.List;

public interface QuizService {

    public List<Quiz> getAllQuiz();

    public Quiz createQuiz(Quiz quiz);

    public Quiz getQuizById(Long id);
}
