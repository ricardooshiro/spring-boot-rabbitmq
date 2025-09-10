package com.messaging.demo.backend.facade;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.messaging.demo.backend.dto.PagtoDTO;
import com.messaging.demo.backend.producer.PagtoRequestProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class PagtoFacade {

    @Autowired
    private PagtoRequestProducer producer;

    public String solicitarPagto(@RequestBody PagtoDTO request) {
        try {
            producer.integrar(request);
        } catch (JsonProcessingException e) {
            return "Ocorreu um erro ao solicitar o pagto... " + e.getMessage();
        }
        return "Pagto Aguardando Confirmacao...";
    }

    public void erroPagto(String payload) {
        System.err.println("===== RESPOSTA ERRO ===== " + payload);
    }

    public void sucessoPagto(String payload) {
        System.out.println("===== RESPOSTA SUCESSO ===== " + payload);
    }
}
