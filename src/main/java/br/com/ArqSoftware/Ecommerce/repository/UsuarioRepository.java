package br.com.ArqSoftware.Ecommerce.repository;

import br.com.ArqSoftware.Ecommerce.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
