package spring.ai.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/ai")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /**
     * call() 동기 호출
     * 전체 생성이 끝나야 응답, 긴 답변일수록 침묵의 대기
     * @param question
     * @return
     */
    @GetMapping("/ask")
    public String ask(@RequestParam String question) {
        return chatClient.prompt().user(question).call().content();
    }

    /**
     * stream() 스트리밍
     * 첫 토큰부터 즉시 응답함
     * 브라우저에서 타자치듯 출력
     * @param question
     * @return
     */
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam String question) {
        return chatClient.prompt()
            .user(question)
            .stream()   // call() 대신 stream()
            .content(); // Flux<String> 토큰이 생성되는 대로 방출
    }
}
