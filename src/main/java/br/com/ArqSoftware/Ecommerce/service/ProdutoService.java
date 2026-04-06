package br.com.ArqSoftware.Ecommerce.service;


import br.com.ArqSoftware.Ecommerce.model.Produto;

public interface ProdutoService {

    Produto cadastrar(Produto produto);

    void atualizarEstoque(Long id, int quantidade);

    Produto buscarPorId(Long id);
}