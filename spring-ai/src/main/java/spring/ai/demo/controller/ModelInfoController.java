package spring.ai.demo.controller;

import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@Slf4j
public class ModelInfoController {

    private final ChatModel chatModel;

    @Value("${spring.ai.openai.chat.model:기본값 사용}")
    private String modelName;

    public ModelInfoController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping("/model")
    public Map<String, String> getModelInfo() {
        if(chatModel instanceof OpenAiChatModel openAiChatModel) {
            modelName = openAiChatModel.getOptions().getModel();

            log.info("현재 실제 사용 모델 : " + modelName);
        }

        return Map.of(
            "chatModelClass", chatModel.getClass().getName(),
            "modelName", modelName
        );
    }
}