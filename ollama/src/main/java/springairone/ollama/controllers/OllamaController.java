package springairone.ollama.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class OllamaController {

    private ChatClient openAiChatModel;
    private ChatClient ollamaAiChatModel;

    public OllamaController(@Qualifier(value = "openAiCustomChatModel") ChatClient openAiChatModel, @Qualifier(value = "ollamaAiChatModel") ChatClient ollamaAiChatModel ){
        this.openAiChatModel = openAiChatModel;
        this.ollamaAiChatModel = ollamaAiChatModel;
    }


//  Direct call ChatClinet but its not the Best Practice
//    public ChatController(OpenAiChatModel openAiChatModel   , OllamaChatModel ollamaChatModel) {
//

    /// /        System.out.println(chatModel.getClass().getName());
    /// /
    /// /        this.chatClient = ChatClient.builder(chatModel).build();
//
//        this.openAiChatClient=ChatClient.builder(openAiChatModel).build();
//        this.ollamaChatClient=ChatClient.builder(ollamaChatModel).build();
//

//    private ChatClient chatClient;
//
//    public OllamaController(ChatClient.Builder builder){
//        this.chatClient = builder.build();
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> OllamaChat(
            @RequestParam(value = "q", required = true) String query
    ){
        String chatContent = this.openAiChatModel.prompt(query).call().content();

        return ResponseEntity.ok(chatContent);
    }

}
