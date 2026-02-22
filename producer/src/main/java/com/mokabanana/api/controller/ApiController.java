package com.mokabanana.api.controller;

import com.mokabanana.api.dto.MessageRequest;
import com.mokabanana.api.dto.MessageResponse;
import com.mokabanana.api.service.MessageProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    private static final Logger log = LoggerFactory.getLogger(ApiController.class);

    private final MessageProducer producer;

    public ApiController(MessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public ResponseEntity<MessageResponse> send(@RequestBody MessageRequest message) {
        log.info("message = {}", message);
        producer.sendMessage("foo.bar.baz", message.message());
        return ResponseEntity.ok(new MessageResponse("SUCCESS"));
    }
}
