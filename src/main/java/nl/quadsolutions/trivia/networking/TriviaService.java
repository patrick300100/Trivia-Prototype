package nl.quadsolutions.trivia.networking;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@AllArgsConstructor
public class TriviaService {
    private final RestTemplate restTemplate;

    private static final String URL = "https://opentdb.com/api.php";

    /**
     * Makes an HTTP request to the Open Trivia Database, fetching the specified number of questions.
     *
     * @param amountOfQuestions the amount of questions to fetch
     * @return the response as a {@link TriviaDBResponse}
     */
    public TriviaDBResponse getTrivia(int amountOfQuestions) {
        String configuredURL = UriComponentsBuilder.fromUriString(URL).queryParam("amount", amountOfQuestions).toUriString();

        return restTemplate.getForObject(configuredURL, TriviaDBResponse.class);
    }
}
