package spring.ai.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AiRunner implements CommandLineRunner {
    private final ChatClient chatClient;

    public AiRunner(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    // prompt > user/system > call/stream > content/entity
    public void run(String... args) throws Exception {
        String answer = chatClient.prompt()
            .user("Spring AI를 한 문장으로 정의해줘")
            .call()
            .content();

        log.info(answer);
    }
}