package nl.quadsolutions.trivia.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Difficulty {
    EASY, MEDIUM, HARD,

    UNKNOWN; //In case new difficulties are added and there is no enum value for it yet

    @JsonCreator
    public static Difficulty fromString(String value) {
        try {
            return Difficulty.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}
