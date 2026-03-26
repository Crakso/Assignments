package com.Assignment.WebApp;

import com.Assignment.WebApp.dto.MessageFormat;
import com.Assignment.WebApp.service.WebMessageService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class handleMessageTest {

    @Autowired
    private WebMessageService webMessageService;

    @Test
    public void handleHiMessage(){
        MessageFormat message = new MessageFormat("hi");
        System.out.println(webMessageService.handleMessages(message).getMessage());
    }
    @Test
    public void handleByeMessage(){
        MessageFormat message = new MessageFormat("bye");
        System.out.println(webMessageService.handleMessages(message).getMessage());
    }
}
