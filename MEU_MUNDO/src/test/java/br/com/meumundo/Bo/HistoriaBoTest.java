package br.com.meumundo.Bo;

import br.com.meumundo.Model.Historia;
import br.com.meumundo.Model.PerfilUsuario;
import br.com.meumundo.Model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HistoriaBoTest {
    private final HistoriaBo bo = new HistoriaBo();

    @Test
    void deveAceitarHistoriaValida() {
        Usuario usuario = new Usuario("Ana", "ana.historia@example.com", "hash", PerfilUsuario.CRIANCA);
        assertDoesNotThrow(() -> bo.validarHistoria(new Historia("Uma aventura", "Descrição", usuario)));
    }

    @Test
    void naoDeveAceitarHistoriaSemTitulo() {
        Usuario usuario = new Usuario("Ana", "ana.historia2@example.com", "hash", PerfilUsuario.CRIANCA);
        assertThrows(IllegalArgumentException.class, () -> bo.validarHistoria(new Historia("", "Descrição", usuario)));
    }
}
