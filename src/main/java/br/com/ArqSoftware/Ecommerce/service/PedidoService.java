package br.com.ArqSoftware.Ecommerce.service;

import br.com.ArqSoftware.Ecommerce.model.Pedido;

import java.util.List;

public interface PedidoService {

    Pedido criar(Pedido pedido);

    float calcularTotal(Pedido pedido);

    void deletar(Long id);

    List<Pedido> listar();

    Pedido buscarPorId(Long id);
}