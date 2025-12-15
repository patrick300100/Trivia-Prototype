package nl.quadsolutions.trivia.networking;

import com.fasterxml.jackson.annotation.JsonProperty;
import nl.quadsolutions.trivia.entities.Question;

import java.util.List;

public record TriviaDBResponse(@JsonProperty("response_code") int responseCode, @JsonProperty("results") List<Question> questions) {}
