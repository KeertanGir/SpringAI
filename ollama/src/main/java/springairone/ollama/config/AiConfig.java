package springairone.ollama.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean(name = "openAiCustomChatModel")
    public ChatClient openAiModel(OpenAiChatModel openAi){
        return ChatClient.builder(openAi).build();
    }

    @Bean(name = "ollamaAiChatModel")
    public ChatClient ollamaAiModel(OllamaChatModel ollamaAi){
        return  ChatClient.builder(ollamaAi).build();
    }

}
