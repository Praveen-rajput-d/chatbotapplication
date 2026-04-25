package com.example.chatbotApplication.Controller;

import com.example.chatbotApplication.Model.Messagerequest;
import com.example.chatbotApplication.Service.chatlogic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class webhookcontroller {
    @Autowired
    private chatlogic chatlogic;

    @PostMapping
    public String receivemessage( @RequestBody Messagerequest request){
        //log in incoming message
        System.out.println("Incoming Message:"+request.getMessage());
        //get reply
        String response=chatlogic.getReply(request.getMessage());
        return response;
    }

}
