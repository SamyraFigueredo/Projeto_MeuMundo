package br.com.meumundo.Bo;

import br.com.meumundo.Model.Historia;

import org.springframework.stereotype.Service;

@Service
public class HistoriaBo {
    public void validarHistoria(Historia historia) {
        if (historia == null) {throw new IllegalArgumentException("A história não pode ser nula.");}
        if (historia.getUsuario() == null) {
            throw new IllegalArgumentException("A história precisa estar associada a um usuário.");}
        if (historia.getTitulo() == null || historia.getTitulo().isBlank()) {
            throw new IllegalArgumentException("O título da história é obrigatório.");
        }
    }
}
