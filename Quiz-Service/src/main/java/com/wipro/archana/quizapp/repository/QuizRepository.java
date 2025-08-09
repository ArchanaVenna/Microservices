package com.wipro.archana.quizapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.archana.quizapp.entities.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz,Integer>  {


}
