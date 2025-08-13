package com.Telusko.Quizapp.dao;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.Telusko.Quizapp.model.Quiz;

import java.util.*;
import java.lang.*;


@Repository
public interface QuizDao extends MongoRepository<Quiz,String>{

}
