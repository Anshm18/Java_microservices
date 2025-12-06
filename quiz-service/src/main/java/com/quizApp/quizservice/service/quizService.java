package com.quizApp.quizservice.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quizApp.quizservice.Dao.QuizDao;
import com.quizApp.quizservice.Feign.QuizInterface;
import com.quizApp.quizservice.model.QuestionWrapper;
import com.quizApp.quizservice.model.Quiz;
import com.quizApp.quizservice.model.Response;

@Service
public class quizService {
    
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title){
        
        List<Integer> questions = quizInterface.getQuestionForQuiz(category, numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestion(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
        Quiz quiz = quizDao.findById(id).get();
        List<Integer> questionIds = quiz.getQuestion();
        return quizInterface.getQuestionsFromIdEntity(questionIds);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> res) {
        return quizInterface.getScore(res);
    }
}
