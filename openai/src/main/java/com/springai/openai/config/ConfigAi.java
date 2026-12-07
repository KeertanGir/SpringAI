package com.springai.openai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigAi {

    @Bean(name = "openAiModel")
    public ChatClient openAiConfig(OpenAiChatModel openAi){
        return ChatClient.builder(openAi).build();
    }
}
