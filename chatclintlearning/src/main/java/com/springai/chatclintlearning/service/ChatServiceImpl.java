package com.springai.chatclintlearning.service;

import com.springai.chatclintlearning.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

//    public ChatServiceImpl(ChatClient.Builder chatClient) {
//        this.chatClient = chatClient.build();
//    }


    public ChatServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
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

//        ------ Way 2 ----
        
//        Prompt prompt1 = new Prompt("Tell me about java").augmentSystemMessage("as a Expert of java programming");
//        String content = chatClient.prompt(prompt1)
//                .call()
//                .content();
        
//        Way 3 ---- Create Your Own Chat Response

        String content = chatClient.prompt(prompt)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();
        var metadata = chatClient.prompt(prompt)
                .call()
                .chatResponse()
                .getResult().getMetadata();

        System.out.println(content);
        System.out.println(metadata);
        return "";
    }

    @Override
    public Tut chatResEntity(String query) {

        Tut response = chatClient.prompt(query)
                .call()
                .entity(Tut.class);

        return response;
    }

    @Override
    public List<Tut> chatResListEntity(String query) {

        List<Tut> list = chatClient.prompt()
                .system("""
                    You are an expert programming teacher.
                    Always return a valid JSON array.
                    Each object must contain:
                    - title
                    - content
                    - developedYear

                    Do not include markdown formatting.
                    Do not include explanations outside the JSON array.
                    """)
                .user(query)
                .call()
                .entity(new ParameterizedTypeReference< List< Tut > >() {
        });

        return list;
    }


//    Learn about defauld option
    public String chatForDefaults(){

//      This will run when this prompt use.
//        This is Promp specific defaults.
        Prompt prompt = new Prompt("Who is Rolando", OllamaChatOptions.builder()
                .model("qwen2.5:1.5b")
                .temperature(0.3)
                .maxTokens(100)
                .build());

        String content = chatClient.prompt(prompt).call().content();

        System.out.println(content);

        return content;
    };

}
