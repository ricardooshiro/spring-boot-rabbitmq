package com.messaging.demo.worker.consumer;

import com.messaging.demo.worker.producer.PagtoErroProducer;
import com.messaging.demo.worker.producer.PagtoSucessoProducer;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PagtoResquestConsumer{
    @Autowired private PagtoErroProducer erroProducer;
    @Autowired private PagtoSucessoProducer sucessoProducer;

    @RabbitListener(queues = {"pagto-request-queue"})
    public void receiveMessage(@Payload Message message) {
        System.out.println(message);
        if (new Random().nextBoolean()) {
            sucessoProducer.gerarResposta("Mensagem de sucesso pagto " + message);
        }  else {
            erroProducer.gerarResposta("ERRO no pagto " + message);
        }
    }
}
