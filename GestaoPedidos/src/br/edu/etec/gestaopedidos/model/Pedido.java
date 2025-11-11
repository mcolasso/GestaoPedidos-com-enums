package br.edu.etec.gestaopedidos.model;

import br.edu.etec.gestaopedidos.model.enums.NivelPrioridade;
import br.edu.etec.gestaopedidos.model.enums.StatusPedido;

public class Pedido {

    // ATRIBUTOS

    private int id;
    private String Nomecliente;

    // ENUMS

    private StatusPedido status;
    private NivelPrioridade prioridade;

    public Pedido(int id, String nomecliente, StatusPedido status, NivelPrioridade prioridade) {
        this.id = id;
        Nomecliente = nomecliente;
        this.status = status;
        this.prioridade = prioridade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomecliente() {
        return Nomecliente;
    }

    public void setNomecliente(String nomecliente) {
        Nomecliente = nomecliente;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public NivelPrioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(NivelPrioridade prioridade) {
        this.prioridade = prioridade;
    }

}
