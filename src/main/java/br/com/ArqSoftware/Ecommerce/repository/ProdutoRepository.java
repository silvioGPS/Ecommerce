package br.com.ArqSoftware.Ecommerce.repository;

import br.com.ArqSoftware.Ecommerce.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
