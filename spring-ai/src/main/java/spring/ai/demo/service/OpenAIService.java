package spring.ai.demo.service;

import spring.ai.demo.model.Answer;
import spring.ai.demo.model.Question;

public interface OpenAIService {

    Answer getAnswer(Question question);
}
