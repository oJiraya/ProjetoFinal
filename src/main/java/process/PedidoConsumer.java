package br.com.pedidos.processing.kafka;

import br.com.pedidos.processing.db.PedidoDoc;
import br.com.pedidos.processing.db.PedidoRepo;
import br.com.pedidos.processing.model.PedidoEvento;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoConsumer {

    private final PedidoRepo repo;

    public PedidoConsumer(PedidoRepo repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "${app.kafka.topic}")
    public void consumir(PedidoEvento evento) {
        PedidoDoc doc = new PedidoDoc(evento.getId(), evento.getCriadoEm(), evento.getDados());
        repo.save(doc);
    }
}
