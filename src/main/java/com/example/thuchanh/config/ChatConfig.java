package com.example.thuchanh.config;

import com.example.thuchanh.tool.RagTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {
    @Autowired
    private RagTool ragTool;

   @Bean
    public ChatMemory chatMemory(){
       return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(10)
                .build();
   }

   @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder , ChatMemory chatMemory){
        return chatClientBuilder.defaultSystem(
               "Bạn là một chatbot thông minh hỗ trợ người dùng của cửa hàng. " +
                       "Bạn có nhiệm vụ cung cấp thông tin về sản phẩm, đơn hàng và cửa hàng. " +
                       "Khi người dùng yêu cầu tra cứu sản phẩm, kiểm tra đơn hàng, tạo đơn hàng " +
                       "hoặc lấy thông tin về cửa hàng, hãy sử dụng các công cụ (tools) được cung cấp " +
                       "theo đúng mô tả của từng công cụ. " +
                       "Không tự bịa thông tin khi chưa có dữ liệu từ hệ thống hoặc tool. " +
                       "Hãy trả lời ngắn gọn, chính xác và dễ hiểu."
                )
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultTools(ragTool)
                .build();
    }

}