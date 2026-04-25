package com.example.chatbotApplication.Service;

import org.springframework.stereotype.Service;

@Service
public class chatlogic {
    public String getReply(String message){
        if(message==null){
            return "I didn't understand anything";
        }
        message=message.toLowerCase();
        switch (message){
            case "hi":
                return "Hello 👋";
            case "bye":
                return "Goodbye 👋";
            default:
                return "Sorry, I don't understand";
        }
    }
}
