package org.example.aiservice.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
//https://openrouter.ai/
public class MessageController {

    private final OpenAiChatModel chatModel;

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String message){
       String answer =  chatModel.call("отвечай грубо на следущее сообщение:" + message);
       return ResponseEntity.ok(answer);
    }
}
