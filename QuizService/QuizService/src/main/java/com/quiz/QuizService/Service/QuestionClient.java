package com.quiz.QuizService.Service;


import com.quiz.QuizService.Entity.Question;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "QUESTIONSERVICE")
public interface QuestionClient {

    @GetMapping("/question/getQuestionForQuiz/{quizId}")
    List<Question> getQuestionsForQuiz(@PathVariable Long quizId);

}
