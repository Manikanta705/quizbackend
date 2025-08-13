package com.Telusko.Quizapp.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import com.Telusko.Quizapp.Service.QuestionService;
import com.Telusko.Quizapp.Service.QuizService;
import com.Telusko.Quizapp.model.Question;
import com.Telusko.Quizapp.model.RespondsWrap;
import com.Telusko.Quizapp.model.questionwrapper;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService quizService;
    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int num,@RequestParam String title){
        return quizService.createQuiz(category,num,title);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<List<questionwrapper>> getMethodName(@PathVariable String id) {
       return quizService.getquizbyid(id);
    }
    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitquiz(@PathVariable String id,@RequestBody List<RespondsWrap>response) {
        
        return quizService.calculateresult(id,response);
    }
    
}
