package br.edu.etec.gestaopedidos;

import br.edu.etec.gestaopedidos.model.enums.NivelPrioridade;
import br.edu.etec.gestaopedidos.model.enums.StatusPedido;
import br.edu.etec.gestaopedidos.model.Pedido;

public class Main {

    public static void main(String[] args) {

        // ✅ CORREÇÃO:
        // Passe os valores na ordem: (int, String, StatusPedido, NivelPrioridade)
        
        Pedido pedidoUrgente = new Pedido(
            101,                         // id
            "Ana Silva",                 // nomecliente
            StatusPedido.ABERTO,         // status
            NivelPrioridade.ALTA         // prioridade
        );
        
        Pedido pedidoNormal = new Pedido(
            102,
            "Bruno Costa",
            StatusPedido.PROCESSANDO,
            NivelPrioridade.BAIXA
        );

        System.out.println("Pedido Urgente: " + pedidoUrgente.getNomecliente());
        System.out.println("Status: " + pedidoUrgente.getStatus());
        
        System.out.println("---");
        
        System.out.println("Pedido Normal: " + pedidoNormal.getNomecliente());
        System.out.println("Status: " + pedidoNormal.getStatus());

    }
}