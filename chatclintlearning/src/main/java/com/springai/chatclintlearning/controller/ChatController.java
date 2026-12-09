package com.springai.chatclintlearning.controller;

import com.springai.chatclintlearning.entity.Tut;
import com.springai.chatclintlearning.service.ChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

//    public ChatClient ollamaAiModel;

//    public ChatController(ChatClient ollamaAiModel) {
//        this.ollamaAiModel = ollamaAiModel;
//    }

//    public ChatClient chatClient;
//
//    public ChatController(ChatClient.Builder builder) {
//        this.chatClient = builder.build();
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam(value = "query", required = true) String query
    ){

        String chat = chatService.chat(query);
        return ResponseEntity.ok( chat );
    }

    @GetMapping("/entityres")
    public ResponseEntity<Tut> chatEntity(
            @RequestParam(value = "query", required = true) String query
    ){
        Tut tutorial = chatService.chatResEntity(query);
        return ResponseEntity.ok( tutorial );
    }

    @GetMapping("/resinlist")
    public ResponseEntity<List<Tut>> chatList(
            @RequestParam(value = "query", required = true) String query
    ){
        List<Tut> tutList = chatService.chatResListEntity(query);
        return ResponseEntity.ok( tutList );
    }

    @GetMapping("/defaults")
    public ResponseEntity<String> chatForDefaults(
            @RequestParam(value = "query", required = true) String query
    ){
        System.out.println(query);
        String chat = chatService.chatForDefaults();
        return ResponseEntity.ok( chat );
    }



}
