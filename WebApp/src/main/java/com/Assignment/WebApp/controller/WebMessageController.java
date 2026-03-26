package com.Assignment.WebApp.controller;

import com.Assignment.WebApp.dto.MessageFormat;
import com.Assignment.WebApp.service.WebMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/webhook")
@RequiredArgsConstructor
public class WebMessageController {

    private final WebMessageService webMessageService;

    @PostMapping
    public ResponseEntity<MessageFormat> handleRequest(@RequestBody MessageFormat messageFormat){
        MessageFormat responseMessage = webMessageService.handleMessages(messageFormat);
        log.info("Response of {} message is {}", messageFormat.getMessage(), responseMessage.getMessage());
        return new ResponseEntity<>(responseMessage, HttpStatus.OK);
    }
}
