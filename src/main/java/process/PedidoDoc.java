package br.com.pedidos.processing.db;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Document("pedidos")
public class PedidoDoc {

    @Id
    private String id;

    private Instant criadoEm;
    private Map<String, Object> dados;

    public PedidoDoc() {}

    public PedidoDoc(String id, Instant criadoEm, Map<String, Object> dados) {
        this.id = id;
        this.criadoEm = criadoEm;
        this.dados = dados;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Instant getCriadoEm() { return criadoEm; }
    public void setCriadoEm(Instant criadoEm) { this.criadoEm = criadoEm; }

    public Map<String, Object> getDados() { return dados; }
    public void setDados(Map<String, Object> dados) { this.dados = dados; }
}
