package br.com.meumundo.Bo;

import br.com.meumundo.Model.ElementoHistoria;
import br.com.meumundo.Exception.RegraNegocioException;

import org.springframework.stereotype.Service;

@Service
public class ElementoHistoriaBo extends BoBase<ElementoHistoria> {
    public void validarHistoriaElemento(ElementoHistoria historiaElemento) { validar(historiaElemento); }
    @Override
    protected void validarCampos(ElementoHistoria historiaElemento) {
        if (historiaElemento.getHistoria() == null) {
            throw new RegraNegocioException("A história precisa ser informada.");}

        if (historiaElemento.getElementoVisual() == null) {
            throw new RegraNegocioException("O elemento visual precisa ser informado.");}

        if (historiaElemento.getOrdem() == null || historiaElemento.getOrdem() <= 0) {
            throw new RegraNegocioException("A ordem deve ser maior que zero.");}
    }
    @Override protected String tipoDoObjeto() { return "A associação"; }
}
