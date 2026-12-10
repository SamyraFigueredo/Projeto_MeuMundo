package br.com.meumundo.Exception;

/** Exceção para violações das regras do domínio Meu Mundo. */
public class RegraNegocioException extends IllegalArgumentException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
