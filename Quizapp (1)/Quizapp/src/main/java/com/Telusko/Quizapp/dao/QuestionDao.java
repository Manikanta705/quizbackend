package com.Telusko.Quizapp.dao;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.stereotype.Repository;

import com.Telusko.Quizapp.model.Question;

import java.util.*;


@Repository
public interface QuestionDao extends MongoRepository<Question, String> {

    List<Question> findByCategory(String category);

    @Aggregation(pipeline = {
        "{ '$match': { 'category': ?0 } }",
        "{ '$sample': { 'size': ?1 } }"
    })
    List<Question> findRandomQuestionsByCategory(String category, int num);
}
