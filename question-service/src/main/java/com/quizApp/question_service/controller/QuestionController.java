package com.quizApp.question_service.controller;


import org.springframework.web.bind.annotation.RestController;

import com.quizApp.question_service.model.Question;
import com.quizApp.question_service.model.QuestionWrapper;
import com.quizApp.question_service.model.Response;
import com.quizApp.question_service.service.questionService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    questionService service;

    @Autowired
    Environment env;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return service.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category) {
        return service.getQuestionByCategory(category);
    }
    
    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return service.addQuestion(question);
    }

    // Generate
    // getQuestion(questionid)
    // getScore

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String categoryName,@RequestParam int numQuestions) {
        return service.getQuestionsForQuiz(categoryName,numQuestions);
    }
    
    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromIdEntity(@RequestBody List<Integer> questionId) {
        System.out.println(env.getProperty("local.server.port"));
        return service.getQuestions(questionId);
    }
    
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {
        return service.getScore(responses);
    }
    
    
}
