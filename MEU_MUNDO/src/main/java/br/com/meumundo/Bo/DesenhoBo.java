package br.com.meumundo.Bo;

import br.com.meumundo.Model.Desenho;
import br.com.meumundo.Exception.RegraNegocioException;
import org.springframework.stereotype.Service;

@Service
public class DesenhoBo extends BoBase<Desenho> {
    public void validarDesenho(Desenho desenho) {
        validar(desenho);
    }

    @Override
    protected void validarCampos(Desenho desenho) {
        if (desenho.getUsuario() == null) {
            throw new RegraNegocioException("O desenho precisa estar associado a um usuário.");
        }
        if (desenho.getTitulo() == null || desenho.getTitulo().isBlank()) {
            throw new RegraNegocioException("O título do desenho é obrigatório.");
        }
    }

    @Override
    protected String tipoDoObjeto() {
        return "O desenho";
    }
}
