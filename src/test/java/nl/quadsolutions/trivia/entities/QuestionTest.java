package nl.quadsolutions.trivia.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuestionTest {
    private Question question;

    @BeforeEach
    public void setup() {
        question = new Question(Type.MULTIPLE, Difficulty.EASY, "Math", "What is 1 + 1?", "2", List.of("1", "3", "4"));
    }

    @Test
    public void allAnswers() {
        assertThat(question.getAllAnswers()).containsExactlyInAnyOrder("1", "2", "3", "4");
    }

    @Test
    public void isCorrectAnswer() {
        assertTrue(question.isCorrectAnswer("2"));
    }

    @Test
    public void isWrongAnswer() {
        assertFalse(question.isCorrectAnswer("4"));
    }
}
