package com.Telusko.Quizapp.Service;
import org.springframework.stereotype.*;
import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.Telusko.Quizapp.dao.QuestionDao;
import com.Telusko.Quizapp.dao.QuizDao;
import com.Telusko.Quizapp.model.Question;
import com.Telusko.Quizapp.model.Quiz;
import com.Telusko.Quizapp.model.RespondsWrap;
import com.Telusko.Quizapp.model.questionwrapper;
@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<String> createQuiz(String category, int num, String title) {
        List<Question> questions=questionDao.findRandomQuestionsByCategory(category,num);
       Quiz quiz=new Quiz();
       quiz.setTitle(title);
       quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }
   public ResponseEntity<List<questionwrapper>> getquizbyid(String id) {
    Optional<Quiz> quiz = quizDao.findById(id);

    if (quiz.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    List<Question> questionsdb = quiz.get().getQuestions();
    List<questionwrapper> questionwrappers = new ArrayList<>();

    for (Question q : questionsdb) {
        questionwrapper qw = new questionwrapper(
            q.getId(),
            q.getQuestionTitle(),
            q.getOption1(),
            q.getOption2(),
            q.getOption3(),
            q.getOption4()
        );
        questionwrappers.add(qw);
    }

    return new ResponseEntity<>(questionwrappers, HttpStatus.OK);
}
   public ResponseEntity<Integer> calculateresult(String id, List<RespondsWrap> response) {
     Optional<Quiz> quiz = quizDao.findById(id);
     List<Question>questions=quiz.get().getQuestions();
     int right=0,i=0;
     for ( RespondsWrap responds:response) {
        if (responds.getResponse().equals(questions.get(i).getRightAnswer())) {
            right++;
        }
        i++;
       }
       return new ResponseEntity<>(right,HttpStatus.OK);
   }

}
