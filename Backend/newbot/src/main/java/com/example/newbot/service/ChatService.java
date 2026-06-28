package com.example.newbot.service;

import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {


private final ChatClient chatClient;
private final VectorStore vectorStore;


public String ask(String question){


var docs =
vectorStore.similaritySearch(question);


String context =
docs.stream()
.map(Document::getText)
.collect(Collectors.joining("\n"));


return chatClient
.prompt()
.user("""
Answer only from this information:%sQuestion:%s""".formatted(context,question)).call().content();

}


}	
