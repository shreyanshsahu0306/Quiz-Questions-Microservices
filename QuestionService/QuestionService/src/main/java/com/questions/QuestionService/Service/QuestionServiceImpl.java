package com.questions.QuestionService.Service;

import com.questions.QuestionService.Entity.Question;
import com.questions.QuestionService.Repo.QuestionRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements  QuestionService{

    private QuestionRepo questionRepo;

    public QuestionServiceImpl(QuestionRepo questionRepo){
        this.questionRepo = questionRepo;
    }
    @Override
    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

    @Override
    public Question getQuestionById(Long id) {
        return questionRepo.findById(id).orElseThrow(() -> new RuntimeException("No question found for Id"));
    }

    @Override
    public Question createQuestion(Question question) {
        return questionRepo.save(question);
    }

    @Override
    public List<Question> getQuestionsByQuizId(Long id) {
        return questionRepo.findByQuizId(id);
    }
}
