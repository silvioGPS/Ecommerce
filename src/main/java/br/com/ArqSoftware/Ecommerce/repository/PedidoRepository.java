package br.com.ArqSoftware.Ecommerce.repository;

import br.com.ArqSoftware.Ecommerce.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
