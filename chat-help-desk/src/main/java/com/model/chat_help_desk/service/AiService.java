package com.model.chat_help_desk.service;

import com.model.chat_help_desk.tools.EmailTool;
import com.model.chat_help_desk.tools.TicketDataTool;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Getter
@Setter
@RequiredArgsConstructor
public class AiService {

    private final ChatClient chatClient;

    private final TicketDataTool ticketDataTool;

    private final EmailTool emailTool;

    @Value("classpath:/system/chathepdesk.st")
    private Resource systemResource;

    public String getResponseFromAssistant(String query, String conversationId) {

       return this.chatClient
               .prompt()
               .advisors( advisorSpec -> advisorSpec
                       .param(ChatMemory.CONVERSATION_ID, conversationId))
               // tool information
               .tools(ticketDataTool, emailTool)
               .system(systemResource)
               .user(query)
               .call()
               .content();
    }

    public Flux<String> streamResponseFromAssistant(String query, String conversationId) {

        return this.chatClient
                .prompt()
                .advisors( advisorSpec -> advisorSpec
                        .param(ChatMemory.CONVERSATION_ID, conversationId))
                // tool information
                .tools(ticketDataTool, emailTool)
                .system(systemResource)
                .user(query)
                .stream()
                .content();
    }

}
