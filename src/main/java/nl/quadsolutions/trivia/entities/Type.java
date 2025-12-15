package nl.quadsolutions.trivia.entities;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Type {
    @JsonProperty("multiple")
    MULTIPLE, //Multiple-choice question

    @JsonProperty("boolean")
    BINARY //True / False question
}
