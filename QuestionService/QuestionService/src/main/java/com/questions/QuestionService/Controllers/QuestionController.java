package com.questions.QuestionService.Controllers;

import com.questions.QuestionService.Entity.Question;
import com.questions.QuestionService.Service.QuestionServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionServiceImpl questionService;

    public QuestionController(QuestionServiceImpl questionService){
        this.questionService = questionService;
    }

    @PostMapping("/create")
    public Question create(@RequestBody Question question){
        return questionService.createQuestion(question);
    }

    @GetMapping("/getAll")
    public List<Question> getAll(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/get/{id}")
    public Question getQuestionById(@PathVariable Long id){
        return questionService.getQuestionById(id);
    }

    @GetMapping("/getQuestionForQuiz/{quizId}")
    public List<Question> getQuestionByQuizId(@PathVariable Long quizId){
        return questionService.getQuestionsByQuizId(quizId);
    }
}
