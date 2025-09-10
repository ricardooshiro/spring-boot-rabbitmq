package com.messaging.demo.backend.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PagtoDTO {
    private String numeroPedido;
    private BigDecimal valor;
    private String produto;
}
