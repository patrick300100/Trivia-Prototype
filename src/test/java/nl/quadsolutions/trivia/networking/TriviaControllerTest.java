package nl.quadsolutions.trivia.networking;

import nl.quadsolutions.trivia.dto.QuestionWithAnswersDTO;
import nl.quadsolutions.trivia.dto.QuestionWithSelectedAnswerDTO;
import nl.quadsolutions.trivia.entities.Difficulty;
import nl.quadsolutions.trivia.entities.Question;
import nl.quadsolutions.trivia.entities.Type;
import nl.quadsolutions.trivia.exceptions.RateLimitExceededException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TriviaController.class)
public class TriviaControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TriviaController triviaController;

    @MockitoBean
    private TriviaService triviaService;

    private TriviaDBResponse correctResponse;

    @BeforeEach
    public void setup() {
        List<Question> question = List.of(
            new Question(
                Type.MULTIPLE,
                Difficulty.EASY,
                "Math",
                "What is 1 + 1?",
                "2",
                List.of("1", "3", "4")
            )
        );

        correctResponse = new TriviaDBResponse(0, question);
    }

    @Test
    public void getQuestionOverHTTP() throws Exception {
        when(triviaService.getTrivia(1)).thenReturn(correctResponse);

        mockMvc.perform(get("/api/question")).andExpectAll(
            status().isOk(),
            jsonPath("$.question").exists(),
            jsonPath("$.answers").exists(),
            jsonPath("$.question").isString(),
            jsonPath("$.answers").isArray()
        );
    }

    @Test
    public void getQuestion() {
        when(triviaService.getTrivia(1)).thenReturn(correctResponse);

        QuestionWithAnswersDTO question = triviaController.getQuestion();

        assertEquals("What is 1 + 1?", question.question());
        assertThat(question.answers()).containsExactlyInAnyOrder("1", "2", "3", "4");
    }

    @Test
    public void exceededRateLimited() {
        HttpClientErrorException exception = HttpClientErrorException.create(
            HttpStatus.TOO_MANY_REQUESTS,
            "",
            null,
            null,
            null
        );

        when(triviaService.getTrivia(1)).thenThrow(exception);

        assertThrows(RateLimitExceededException.class, () -> triviaController.getQuestion());
    }

    @Test
    public void exceededRateLimitedOverHTTP() throws Exception {
        HttpClientErrorException exception = HttpClientErrorException.create(
            HttpStatus.TOO_MANY_REQUESTS,
            "",
            null,
            null,
            null
        );

        when(triviaService.getTrivia(1)).thenThrow(exception);

        mockMvc.perform(get("/api/question")).andExpect(status().isTooManyRequests());
    }

    @Test
    public void checkAnswerOverHTTP() throws Exception {
        when(triviaService.getTrivia(1)).thenReturn(correctResponse);
        triviaController.getQuestion();

        mockMvc.perform(post("/api/checkanswers")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"question\": \"What is 1 + 1?\", \"answer\": \"2\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isBoolean());
    }

    @Test
    public void checkAnswer() {
        when(triviaService.getTrivia(1)).thenReturn(correctResponse);
        triviaController.getQuestion();

        assertTrue(triviaController.checkAnswers(new QuestionWithSelectedAnswerDTO("What is 1 + 1?", "2")));
    }
}
