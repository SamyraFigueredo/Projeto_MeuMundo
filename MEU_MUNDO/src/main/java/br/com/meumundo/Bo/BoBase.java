package br.com.meumundo.Bo;

import br.com.meumundo.Exception.RegraNegocioException;

/** Classe abstrata com o fluxo comum de validação das regras de negócio. */
public abstract class BoBase<T> implements Validador<T> {
    @Override
    public final void validar(T objeto) {
        if (objeto == null) {
            throw new RegraNegocioException(tipoDoObjeto() + " não pode ser nulo.");
        }
        validarCampos(objeto);
    }

    protected abstract void validarCampos(T objeto);

    protected abstract String tipoDoObjeto();
}
