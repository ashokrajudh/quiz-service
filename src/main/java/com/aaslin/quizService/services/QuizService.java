package com.aaslin.quizService.services;


import com.aaslin.quizService.models.Question;
import com.aaslin.quizService.models.Quiz;
import com.aaslin.quizService.models.Response;
import com.aaslin.quizService.repositories.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.aaslin.quizService.models.QuestionWrapper;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;
//    @Autowired
//    QuestionRepository questionRepository;
    public ResponseEntity<String> createQuiz(String category, int numberOfQuestions, String title) {
//
//        List<Question> questionList = questionRepository.findRandomQuestionsByCategory(category,numberOfQuestions );
//
//        Quiz quiz = new Quiz();
//        quiz.setTitle(title);
//        quiz.setQuestionList(questionList);
//        quizRepository.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);


    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestionsById(int id) {

        Optional<Quiz> quiz = quizRepository.findById(id);
        List<Question> quizMappedQuestions = quiz.get().getQuestionList();
        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        for(Question q : quizMappedQuestions)
        {
            QuestionWrapper questionWrapper = new QuestionWrapper(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );

            questionWrappers.add(questionWrapper);
        }

        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);



    }

    public ResponseEntity<String> calculateQuizResult(int id, List<Response> response) {
                    Optional<Quiz> quiz = quizRepository.findById(id);
                    List<Question> questions = quiz.get().getQuestionList();
                    int correctAnswer = 0;
                    int reponseIndex = 0;

                    for(Question question : questions)
                    {
                        if(question.getRightAnswer().equals(response.get(reponseIndex).getResponse()))
                        {
                            correctAnswer++;
                            reponseIndex++;
                        }
                    }
                      return new ResponseEntity<>(correctAnswer +"are correct out of " + questions.size() +"Questions", HttpStatus.OK);
    }
}
