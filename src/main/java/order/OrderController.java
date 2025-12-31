package br.com.pedidos.order.api;

import br.com.pedidos.order.kafka.PedidoProducer;
import br.com.pedidos.order.model.PedidoEvento;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final PedidoProducer producer;

    public OrderController(PedidoProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoEvento criar(@RequestBody Map<String, Object> dados) {
        String id = UUID.randomUUID().toString();
        PedidoEvento evento = new PedidoEvento(id, Instant.now(), dados);
        producer.enviar(evento);
        return evento;
    }
}
