package br.com.meumundo.Bo;

import br.com.meumundo.Model.ElementoVisual;
import br.com.meumundo.Exception.RegraNegocioException;

import org.springframework.stereotype.Service;

@Service
public class ElementoVisualBo extends BoBase<ElementoVisual> {
    public void validarElementoVisual(ElementoVisual elemento) { validar(elemento); }
    @Override
    protected void validarCampos(ElementoVisual elemento) {
        if (elemento.getNome() == null || elemento.getNome().isBlank()) {
            throw new RegraNegocioException("O nome do elemento visual é obrigatório.");}

        if (elemento.getTipo() == null) {
            throw new RegraNegocioException("O tipo do elemento visual é obrigatório.");}
    }
    @Override protected String tipoDoObjeto() { return "O elemento visual"; }
}
