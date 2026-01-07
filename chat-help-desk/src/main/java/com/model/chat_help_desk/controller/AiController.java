package com.model.chat_help_desk.controller;

import com.model.chat_help_desk.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/chathelpdesk")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:5173")
public class AiController {

    private AiService aiService;

    @PostMapping
    public ResponseEntity<String> getResponse(@RequestBody String query,
                                              @RequestHeader("ConversationId") String ConversationId) {
        return ResponseEntity.ok(aiService.getResponseFromAssistant(query, ConversationId));
    }

    @PostMapping(value = "/stream")
    public Flux<String> streamResponse(@RequestBody String query,
                                       @RequestHeader("ConversationId") String ConversationId) {
        return aiService.streamResponseFromAssistant(query, ConversationId);
    }
}
