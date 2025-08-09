package com.wipro.archana.quizapp.services;



import java.util.List;

import org.springframework.stereotype.Service;

import com.wipro.archana.quizapp.entities.QuestionWrapper;
import com.wipro.archana.quizapp.entities.Quiz;
import com.wipro.archana.quizapp.entities.Response;
import com.wipro.archana.quizapp.feign.QuizInterface;
import com.wipro.archana.quizapp.repository.QuizRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements QuizService {
	
	private  final QuizRepository quizRepository;
	private final QuizInterface quizInterface ;

	@Override
	public Quiz createQuiz(String category, String level, String title) {

		List<Integer> questionIdsForQuiz= quizInterface.getQuestionsForQuiz(category,level);
		Quiz quiz=new Quiz();
		quiz.setTitle(title);
		quiz.setQuestionsIds(questionIdsForQuiz);
		
		return quizRepository.save(quiz);
	
	}

	@Override
	public List<QuestionWrapper> getQuizQuestion(Integer id) {
		Quiz quiz=quizRepository.findById(id).get();
		List<Integer> questionsIds=quiz.getQuestionsIds();
		
			return quizInterface.getQuestionforQuizbyQuizID(questionsIds);
		
	
	}

	
	@Override
	public Integer calculateResult(Integer id, List<Response> responses) {
		
		return quizInterface.getScore(responses);
	}
	

}
