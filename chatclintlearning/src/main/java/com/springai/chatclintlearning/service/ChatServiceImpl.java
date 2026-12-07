package com.springai.chatclintlearning.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @Override
    public String chat(String query) {
        String prompt = "Tell me About virat kolhi";

//        Call the LLM for response

//         ----- Way 1 ----
//        String content = chatClient.prompt()
//                .user(prompt)
//                .system("as the Expert of cricket")
//                .call()
//                .content();


//        augmentSystemMessage() existing system message ko replace karne ke bajaye usmein additional instruction add karta hai.
//         -> System Message = AI ko kaise behave karna hai.
//         -> User Message = AI se kya poochna hai.
//         -> augmentSystemMessage() = Existing system instructions mein additional instructions add karna.

        Prompt prompt1 = new Prompt("Tell me about java").augmentSystemMessage("as a Expert of java programming");
        String content = chatClient.prompt(prompt1).call().content();

        System.out.println(content);
        return content;
    }
}
