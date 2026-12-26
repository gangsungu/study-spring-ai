package spring.ai.demo.service;

import java.util.Map;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import spring.ai.demo.model.Answer;
import spring.ai.demo.model.Question;

@Service
public class OpenAIServiceImpl implements OpenAIService  {

    // 사용자 입력은 템플릿 본문이 아니라 변수 값으로 넣어야 { }가 포함돼도 안전함
    private static final PromptTemplate QUESTION_TEMPLATE = new PromptTemplate("""
        다음 질문에 초보자도 이해할 수 있게 답변해줘.
        질문: {question}
        """);

    private final ChatModel chatModel;

    public OpenAIServiceImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public Answer getAnswer(Question question) {
        Prompt prompt = QUESTION_TEMPLATE.create(Map.of("question", question.question()));
        ChatResponse response = chatModel.call(prompt);

        return new Answer(response.getResult().getOutput().getText());
    }
}
