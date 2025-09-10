package com.messaging.demo.backend.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.messaging.demo.backend.dto.PagtoDTO;
import com.messaging.demo.backend.facade.PagtoFacade;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PagtoResponseErroConsumer {
    @Autowired private PagtoFacade pagtoFacade;

    @RabbitListener(queues = {"pagto-response-erro-queue"})
    public void receive(@Payload Message message) {
        System.out.println("Message " + message + " " + LocalDateTime.now());
        String payload = String.valueOf(message.getPayload());

        pagtoFacade.erroPagto(payload);

    }
}
