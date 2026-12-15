package com.lucesdentro.pedidos.controller;

import com.lucesdentro.pedidos.dto.PedidoRequest;
import com.lucesdentro.pedidos.eventos.PedidoCreado;
import com.lucesdentro.pedidos.service.PedidoProducer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/pedidos")
public class PedidoController
{

    private final PedidoProducer pedidoProducer;

    //Constructor
    public PedidoController(PedidoProducer pedidoProducer){this.pedidoProducer=pedidoProducer;}

    @PostMapping
    public ResponseEntity<PedidoCreado> create(@RequestBody PedidoRequest pedidoRequest)
    {
        String uuid = UUID.randomUUID().toString();

        PedidoCreado pCreado = new PedidoCreado(uuid,
                pedidoRequest.cliente(), pedidoRequest.producto(), pedidoRequest.cantidad());

        if(pedidoProducer.enviar(pCreado))
            return new ResponseEntity<>(pCreado, HttpStatus.ACCEPTED);

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }
}
