package com.messaging.demo.worker.producer;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PagtoSucessoProducer {
    @Autowired
    private AmqpTemplate amqpTemplate;

    public void gerarResposta(String mensagem) {
        amqpTemplate.convertAndSend("pagto-response-sucesso-exchange",
                "pagto-response-sucesso-queue-route-key\t",
                mensagem);
    }
}
