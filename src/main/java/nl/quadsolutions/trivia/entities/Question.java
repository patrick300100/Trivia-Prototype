package nl.quadsolutions.trivia.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.text.StringEscapeUtils;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record Question(
    Type type,
    Difficulty difficulty,
    String category,
    String question, //The actual question
    @JsonProperty("correct_answer") String correctAnswer,
    @JsonProperty("incorrect_answers") List<String> wrongAnswers
) {
    public Question {
        //Unescaping HTML characters
        question = StringEscapeUtils.unescapeHtml4(question);
        correctAnswer = StringEscapeUtils.unescapeHtml4(correctAnswer);
        wrongAnswers = wrongAnswers.stream().map(StringEscapeUtils::unescapeHtml4).toList();
    }

    /**
     * Gets all the possible answers for this question. This means all wrong answers + the correct answer.
     *
     * @return a shuffled list containing all wrong answers, and the correct answer
     */
    public List<String> getAllAnswers() {
        List<String> answers = Stream.concat(wrongAnswers.stream(), Stream.of(correctAnswer)).collect(Collectors.toList());
        Collections.shuffle(answers); //Shuffling the answers to prevent predictability (otherwise correct answer is always last)

        return answers;
    }

    /**
     * Checks whether the given answer is the correct answer.
     *
     * @param selectedAnswer the answer that the user selected
     * @return {@code true} if the given answer is the correct answer, and {@code false} if it is the wrong answer
     */
    public boolean isCorrectAnswer(String selectedAnswer) {
        return selectedAnswer.equals(correctAnswer);
    }
}
