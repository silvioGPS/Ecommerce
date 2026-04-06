package br.com.ArqSoftware.Ecommerce.service.impl;


import br.com.ArqSoftware.Ecommerce.model.Pagamento;
import br.com.ArqSoftware.Ecommerce.model.Pedido;
import br.com.ArqSoftware.Ecommerce.repository.PedidoRepository;
import br.com.ArqSoftware.Ecommerce.service.PagamentoService;
import org.springframework.stereotype.Service;

@Service
public class PagamentoServiceImpl implements PagamentoService {

    private final PedidoRepository pedidoRepository;

    public PagamentoServiceImpl(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Pedido processar(Long pedidoId, Pagamento pagamento) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado: " + pedidoId));

        pagamento.setValor(pedido.getTotal());
        pagamento.confirmarPagamento();

        pedido.setPagamento(pagamento);
        pedido.setStatus("PAGO");

        return pedidoRepository.save(pedido);
    }
}