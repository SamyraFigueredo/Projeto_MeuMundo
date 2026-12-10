package br.com.meumundo.Repository;

import br.com.meumundo.Model.PerfilUsuario;
import br.com.meumundo.Model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UsuarioRepositoryTest {
    @Autowired
    private UsuarioRepository repository;

    @Test
    void deveExecutarCrudDeUsuario() {
        Usuario criado = repository.save(new Usuario("Teste DAO", "dao-" + System.nanoTime() + "@example.com", "hash", PerfilUsuario.RESPONSAVEL));
        assertTrue(repository.findById(criado.getCodUsuario()).isPresent());

        criado.setNome("Teste DAO atualizado");
        repository.save(criado);
        assertEquals("Teste DAO atualizado", repository.findById(criado.getCodUsuario()).orElseThrow().getNome());

        repository.deleteById(criado.getCodUsuario());
        assertFalse(repository.existsById(criado.getCodUsuario()));
    }
}
