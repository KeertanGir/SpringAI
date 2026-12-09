package com.springai.chatclintlearning.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigAi {

//    @Bean(name = "ollamaAiModel")
//    public ChatClient ollamaModel(OllamaChatModel ollama){
//        return ChatClient.builder(ollama).build();
//    }


//    Hum yeh bhi use kar saghte hain
//    @Bean
//    public ChatClient chatClient(ChatClient.Builder builder){
//        return builder.build();
//    }

//    We are using this for set options for our chatClint, when you use chatClint that Default Setting will be used.
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder.defaultOptions( OllamaChatOptions.builder()
                .model("qwen2.5:1.5b")
                .temperature(0.7)
                .maxTokens(100)
        ).build();
    }


}
