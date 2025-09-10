package com.messaging.demo.worker.producer;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PagtoErroProducer {
    @Autowired
    private AmqpTemplate amqpTemplate;

    public void gerarResposta(String mensagem) {
        amqpTemplate.convertAndSend("pagto-response-erro-exchange",
                "pagto-response-erro-queue-route-key",
                mensagem);
    }
}
