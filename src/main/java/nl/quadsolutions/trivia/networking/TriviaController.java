package nl.quadsolutions.trivia.networking;

import lombok.AllArgsConstructor;
import nl.quadsolutions.trivia.dto.QuestionWithSelectedAnswerDTO;
import nl.quadsolutions.trivia.entities.Question;
import nl.quadsolutions.trivia.dto.QuestionWithAnswersDTO;
import nl.quadsolutions.trivia.exceptions.RateLimitExceededException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class TriviaController {
    private final TriviaService triviaService;
    private final Map<String, Question> sentQuestions = new HashMap<>();

    /**
     * This endpoint gets a question from Open Trivia Database.
     *
     * @return a question from the Open Trivia Database
     * @throws RateLimitExceededException if the user asks for a next question 2 or more times within 5 seconds of the previous call
     */
    @GetMapping("/question")
    public QuestionWithAnswersDTO getQuestion() {
        try {
            Question q = triviaService.getTrivia(1).questions().getFirst();
            sentQuestions.put(q.question(), q);
            return new QuestionWithAnswersDTO(q.question(), q.getAllAnswers());
        } catch(HttpClientErrorException.TooManyRequests e) {
            throw new RateLimitExceededException("Fetching questions can only be done once every 5 seconds.", e);
        }
    }

    /**
     * This endpoint checks whether the answer that the user selected is correct.
     *
     * @param qwsa the selected answer
     * @return {@code true} if the selected answer is the correct answer to the question. {@code false} if not.
     */
    @PostMapping("/checkanswers")
    public boolean checkAnswers(@RequestBody QuestionWithSelectedAnswerDTO qwsa) {
        Question q = sentQuestions.get(qwsa.question());

        return q.isCorrectAnswer(qwsa.answer());
    }
}
