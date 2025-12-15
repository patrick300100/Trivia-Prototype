package nl.quadsolutions.trivia.networking;

import nl.quadsolutions.trivia.entities.Difficulty;
import nl.quadsolutions.trivia.entities.Question;
import nl.quadsolutions.trivia.entities.Type;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static nl.quadsolutions.trivia.TestUtils.readJSONFromFile;
import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@SpringBootTest
public class TriviaServiceTest {
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private TriviaService triviaService;

    private MockRestServiceServer mockServer;

    @BeforeEach
    public void setup() {
        mockServer = MockRestServiceServer.createServer(restTemplate);
    }

    @Test
    public void getOneQuestion() {
        String jsonResponse = readJSONFromFile("one_question.json");

        mockServer.expect(requestTo("https://opentdb.com/api.php?amount=1"))
            .andExpect(method(HttpMethod.GET))
            .andRespond(withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        TriviaDBResponse response = triviaService.getTrivia(1);

        TriviaDBResponse expected = new TriviaDBResponse(
            0,
            List.of(
                new Question(
                    Type.MULTIPLE,
                    Difficulty.EASY,
                    "Math",
                    "What is 1 + 1?",
                    "2",
                    List.of("1", "3", "4")
                )
            )
        );

        assertEquals(expected, response);

        mockServer.verify();
    }

    @Test
    public void questionIsEscaped() {
        String jsonResponse = readJSONFromFile("question_needs_escaping.json");

        mockServer.expect(requestTo("https://opentdb.com/api.php?amount=1"))
            .andExpect(method(HttpMethod.GET))
            .andRespond(withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        TriviaDBResponse response = triviaService.getTrivia(1);

        String expectedQuestion = "Kanye West's \"Gold Digger\" featured which Oscar-winning actor?";

        assertEquals(expectedQuestion, response.questions().getFirst().question());
    }
}
