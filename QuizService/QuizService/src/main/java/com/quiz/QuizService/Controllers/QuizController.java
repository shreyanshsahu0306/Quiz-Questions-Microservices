package com.quiz.QuizService.Controllers;


import com.quiz.QuizService.Entity.Quiz;
import com.quiz.QuizService.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private QuizService quizService;

    @Autowired
    public QuizController(QuizService quizService){
        this.quizService = quizService;
    }

    @GetMapping("/getAll")
    public List<Quiz> findAll(){
        return quizService.getAllQuiz();
    }

    @PostMapping("/create")
    public Quiz createQuiz(@RequestBody Quiz quiz){
        return quizService.createQuiz(quiz);
    }

    @GetMapping("get/{id}")
    public Quiz getById(@PathVariable Long id){
        return quizService.getQuizById(id);
    }

}
