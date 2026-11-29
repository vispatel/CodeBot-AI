package com.codebot.codebot;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(
            @RequestBody Map<String, String> request) {

        String message = request.get("message");
        String mode = request.getOrDefault("mode", "general");

        String answer = chatService.getResponse(message, mode);

        return Map.of("reply", answer);
    }
}