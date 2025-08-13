package com.Telusko.Quizapp.Service;
import org.springframework.stereotype.*;
import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.Telusko.Quizapp.dao.QuestionDao;
import com.Telusko.Quizapp.model.Question;
@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<List<Question>> getallQuestions() {
        try {
        return  new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
        } catch (Exception e) {
           e.printStackTrace();
        }
        return  new ResponseEntity<>(new ArrayList(),HttpStatus.BAD_REQUEST);

    }
    public ResponseEntity<List<Question>> getallQuestionsbycategory(String category) {
        try{
        return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList(),HttpStatus.BAD_REQUEST);
    }
    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        return new ResponseEntity<>("Success",HttpStatus.CREATED);
        // throw new UnsupportedOperationException("Unimplemented method 'addQuestion'");
    }
}
  