package com.questions.QuestionService.Service;


import com.questions.QuestionService.Entity.Question;
import java.util.*;
public interface QuestionService {

    public List<Question> getAllQuestions();

    public Question getQuestionById(Long id);

    public Question createQuestion(Question question);

    public List<Question> getQuestionsByQuizId(Long id);
}
