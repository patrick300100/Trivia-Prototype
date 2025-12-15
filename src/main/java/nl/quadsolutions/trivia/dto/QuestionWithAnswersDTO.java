package nl.quadsolutions.trivia.dto;

import java.util.List;

public record QuestionWithAnswersDTO(String question, List<String> answers) {}