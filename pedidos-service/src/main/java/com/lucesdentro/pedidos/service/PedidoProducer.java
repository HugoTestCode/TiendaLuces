package com.lucesdentro.pedidos.service;

import com.lucesdentro.pedidos.eventos.PedidoCreado;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class PedidoProducer {

    private final KafkaTemplate<String, PedidoCreado> kafkaTemplate;
    private final String topic;

    public PedidoProducer(KafkaTemplate<String,PedidoCreado> kafkaTemplate, @Value("${app.topics.pedidos-creados}")String topic){
        this.kafkaTemplate=kafkaTemplate;
        this.topic=topic;
    }

    public Boolean enviar(PedidoCreado pedido){
        try
        {
            kafkaTemplate.send(topic,pedido.pedidoId(),pedido).get(10, TimeUnit.SECONDS);
        }
        catch(Exception e){
            return false;
        }

        return true;
    }
}
