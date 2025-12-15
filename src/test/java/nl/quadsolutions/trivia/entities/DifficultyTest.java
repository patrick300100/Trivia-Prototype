package nl.quadsolutions.trivia.entities;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DifficultyTest {
    @ParameterizedTest
    @CsvSource({"easy, EASY", "medium, MEDIUM", "hard, HARD"})
    public void correctlyParsedDifficulty(String input, Difficulty expected) {
        assertEquals(expected, Difficulty.fromString(input));
    }

    @Test
    public void newDifficulty() {
        assertEquals(Difficulty.UNKNOWN, Difficulty.fromString("very hard"));
    }
}
