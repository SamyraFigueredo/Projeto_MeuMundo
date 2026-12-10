package br.com.meumundo.Bo;

import br.com.meumundo.Model.Desenho;

import org.springframework.stereotype.Service;

@Service
public class DesenhoBo {
    public void validarDesenho(Desenho desenho) {
        if (desenho == null) {throw new IllegalArgumentException("O desenho não pode ser nulo.");}

        if (desenho.getUsuario() == null) {
            throw new IllegalArgumentException("O desenho precisa estar associado a um usuário.");}
        if (desenho.getTitulo() == null || desenho.getTitulo().isBlank()) {
            throw new IllegalArgumentException("O título do desenho é obrigatório.");}
    }
}
