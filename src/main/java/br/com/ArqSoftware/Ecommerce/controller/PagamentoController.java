package br.com.ArqSoftware.Ecommerce.controller;



import br.com.ArqSoftware.Ecommerce.model.Pagamento;
import br.com.ArqSoftware.Ecommerce.model.Pedido;
import br.com.ArqSoftware.Ecommerce.service.PagamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final PagamentoService pagamentoService;

    public PagamentoController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @PostMapping("/{pedidoId}")
    public ResponseEntity<Pedido> processar(
            @PathVariable Long pedidoId,
            @RequestBody Pagamento pagamento) {
        return ResponseEntity.ok(pagamentoService.processar(pedidoId, pagamento));
    }
}