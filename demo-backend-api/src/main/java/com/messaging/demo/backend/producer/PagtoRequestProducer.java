package com.messaging.demo.backend.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.messaging.demo.backend.dto.PagtoDTO;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PagtoRequestProducer {
    @Autowired
    private AmqpTemplate  amqpTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void integrar(PagtoDTO pagtoDTO) throws JsonProcessingException {
        amqpTemplate.convertAndSend(
                "pagto-request-exchange",
                "pagto-request-queue-route-key",
                objectMapper.writeValueAsString(pagtoDTO)
        );
    }
}
