package bhuban.springframework.springairag.services;

import bhuban.springframework.springairag.model.Answer;
import bhuban.springframework.springairag.model.Question;

public interface OpenAIService {
    Answer getAnswer(Question question);
}
