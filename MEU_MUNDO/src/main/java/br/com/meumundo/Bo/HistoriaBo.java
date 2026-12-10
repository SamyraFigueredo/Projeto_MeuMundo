package br.com.meumundo.Bo;

import br.com.meumundo.Model.Historia;
import br.com.meumundo.Exception.RegraNegocioException;

import org.springframework.stereotype.Service;

@Service
public class HistoriaBo extends BoBase<Historia> {
    public void validarHistoria(Historia historia) { validar(historia); }
    @Override
    protected void validarCampos(Historia historia) {
        if (historia.getUsuario() == null) {
            throw new RegraNegocioException("A história precisa estar associada a um usuário.");}
        if (historia.getTitulo() == null || historia.getTitulo().isBlank()) {
            throw new RegraNegocioException("O título da história é obrigatório.");
        }
    }
    @Override protected String tipoDoObjeto() { return "A história"; }
}
