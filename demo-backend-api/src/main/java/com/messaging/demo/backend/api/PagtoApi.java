package com.messaging.demo.backend.api;

import com.messaging.demo.backend.dto.PagtoDTO;
import com.messaging.demo.backend.facade.PagtoFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagtos")
public class PagtoApi {
    @Autowired
    private PagtoFacade pagtoFacade;

    @PostMapping
    public String processar(@RequestBody PagtoDTO request) {
        return pagtoFacade.solicitarPagto(request);
    }
}
