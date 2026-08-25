package com.example.thuchanh.controller;

import com.example.thuchanh.model.dto.request.ChatRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/chat")
public class ChatController {
    @Autowired
    private ChatClient chatClient;
    @Autowired
    private VectorStore vectorStore;
    @PostMapping
    public String handleChat(@RequestBody ChatRequest chatRequest){
        return  chatClient.prompt()
                .user(chatRequest.getMessage())
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id",chatRequest.getConversationId()))
                .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .call()
                .content();
    }
}
