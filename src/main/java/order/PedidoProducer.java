package br.com.pedidos.order.kafka;

import br.com.pedidos.order.model.PedidoEvento;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PedidoProducer {

    private final KafkaTemplate<String, PedidoEvento> kafkaTemplate;
    private final String topic;

    public PedidoProducer(
            KafkaTemplate<String, PedidoEvento> kafkaTemplate,
            @Value("${app.kafka.topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void enviar(PedidoEvento evento) {
        kafkaTemplate.send(topic, evento.getId(), evento);
    }
}
