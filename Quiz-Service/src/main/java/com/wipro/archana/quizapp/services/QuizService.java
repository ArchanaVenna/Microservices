package com.wipro.archana.quizapp.services;

import java.util.List;

import com.wipro.archana.quizapp.entities.QuestionWrapper;
import com.wipro.archana.quizapp.entities.Quiz;
import com.wipro.archana.quizapp.entities.Response;

public interface QuizService  {

	 Quiz createQuiz(String category, String level, String title);

	 List<QuestionWrapper> getQuizQuestion(Integer id);

	 Integer calculateResult(Integer id, List<Response> responses);


		

	
}
