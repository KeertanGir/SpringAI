package com.springai.chatclintlearning.service;

import com.springai.chatclintlearning.entity.Tut;

import java.util.List;

public interface ChatService {

    String chat(String query);

    Tut chatResEntity(String query);

    List<Tut> chatResListEntity(String query);

//    This is for learning defaults options.
    String chatForDefaults();

}
