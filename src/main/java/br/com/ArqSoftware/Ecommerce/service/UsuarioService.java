package br.com.ArqSoftware.Ecommerce.service;

import br.com.ArqSoftware.Ecommerce.model.Usuario;


import java.util.List;

public interface UsuarioService {

    Usuario cadastrar(Usuario usuario);

    Usuario buscarPorId(Long id);

    List<Usuario> listar();
}