package br.com.pedidos.processing.db;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface PedidoRepo extends MongoRepository<PedidoDoc, String> {
}
