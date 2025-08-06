package com.quiz.QuizService.Service;

import com.quiz.QuizService.Entity.Quiz;
import com.quiz.QuizService.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService{

    private QuizRepo quizRepo;

    private QuestionClient questionClient;

    @Autowired
    public QuizServiceImpl(QuizRepo quizRepo, QuestionClient questionClient){
        this.quizRepo = quizRepo;
        this.questionClient = questionClient;
    }

    @Override
    public List<Quiz> getAllQuiz() {
        List<Quiz> quizzes = quizRepo.findAll();
       return quizzes.stream().map(quiz -> {
           quiz.setQuestions(questionClient.getQuestionsForQuiz(quiz.getId()));
           return quiz;
       }).collect(Collectors.toList());

    }

    @Override
    public Quiz createQuiz(Quiz quiz) {
        return quizRepo.save(quiz);
    }

    @Override
    public Quiz getQuizById(Long id) {

        Quiz quiz = quizRepo.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
        if(quiz!=null){
            quiz.setQuestions(questionClient.getQuestionsForQuiz(quiz.getId()));
        }
        return quiz;
    }
}
