package br.com.pedidos.print.kafka;

import br.com.pedidos.print.model.PedidoEvento;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PedidoConsumer {

    private final Map<String, String> status = new ConcurrentHashMap<>();

    @KafkaListener(topics = "${app.kafka.topic}")
    public void consumir(PedidoEvento evento) {
        status.put(evento.getId(), "PROCESSANDO");
        System.out.println("PRINT-SERVICE -> Pedido recebido: " + evento.getId());
        System.out.println("Dados: " + evento.getDados());
        status.put(evento.getId(), "IMPRIMIDO");
        System.out.println("Status: " + status.get(evento.getId()));
        System.out.println("-----");
    }
}
