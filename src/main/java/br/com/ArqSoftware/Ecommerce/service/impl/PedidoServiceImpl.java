package br.com.ArqSoftware.Ecommerce.service.impl;

import br.com.ArqSoftware.Ecommerce.exception.ResourceNotFoundException;
import br.com.ArqSoftware.Ecommerce.model.ItemPedido;
import br.com.ArqSoftware.Ecommerce.model.Pedido;
import br.com.ArqSoftware.Ecommerce.model.Produto;
import br.com.ArqSoftware.Ecommerce.repository.PedidoRepository;
import br.com.ArqSoftware.Ecommerce.service.FreteService;
import br.com.ArqSoftware.Ecommerce.service.PagamentoService;
import br.com.ArqSoftware.Ecommerce.service.PedidoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final FreteService freteService;
    private final PagamentoService pagamentoService;

    private Logger logger = LoggerFactory.getLogger(PedidoServiceImpl.class.getName());


    public PedidoServiceImpl(PedidoRepository pedidoRepository,
                             FreteService freteService,
                             PagamentoService pagamentoService) {
        this.pedidoRepository = pedidoRepository;
        this.freteService = freteService;
        this.pagamentoService = pagamentoService;
    }

    @Override
    public Pedido criar(Pedido pedido) {
        logger.info("Criando Pedido!");
        pedido.setStatus("PENDENTE");
        pedido.setTotal(calcularTotal(pedido));
        return pedidoRepository.save(pedido);
    }

    @Override
    public float calcularTotal(Pedido pedido) {
        float subtotal = pedido.getItens().stream()
                .map(ItemPedido::calcularSubtotal)
                .reduce(0f, Float::sum);
        return subtotal + pedido.getFrete();
    }

    @Override
    public void deletar(Long id) {
        logger.info("Deletando Pedido");
        pedidoRepository.deleteById(id);
    }

    @Override
    public List<Pedido> listar() {
        logger.info("Listando todos os pedidos");
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        logger.info("Buscando Pedido por ID");
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não existe pedido com esse ID"));
    }

}