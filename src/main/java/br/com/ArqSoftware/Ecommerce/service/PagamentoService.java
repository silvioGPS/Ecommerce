package br.com.ArqSoftware.Ecommerce.service;

import br.com.ArqSoftware.Ecommerce.model.Pagamento;
import br.com.ArqSoftware.Ecommerce.model.Pedido;

public interface PagamentoService {

    Pedido processar(Long pedidoId, Pagamento pagamento);
}