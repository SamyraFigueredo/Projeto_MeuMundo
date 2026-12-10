package br.com.meumundo.Bo;

/** Contrato comum para as regras de validação do domínio. */
public interface Validador<T> {
    void validar(T objeto);
}
