package com.lucesdentro.pedidos.eventos;

public record PedidoCreado(String pedidoId, String cliente, String producto, Integer cantidad) {
}
