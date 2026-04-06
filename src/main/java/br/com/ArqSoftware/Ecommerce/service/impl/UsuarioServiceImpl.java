package br.com.ArqSoftware.Ecommerce.service.impl;

import br.com.ArqSoftware.Ecommerce.model.Usuario;
import br.com.ArqSoftware.Ecommerce.repository.UsuarioRepository;
import br.com.ArqSoftware.Ecommerce.service.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Usuario cadastrar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + id));
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }
}