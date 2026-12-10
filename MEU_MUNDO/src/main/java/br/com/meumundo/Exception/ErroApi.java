package br.com.meumundo.Exception;

import java.time.LocalDateTime;

public record ErroApi(LocalDateTime momento, int status, String erro, String mensagem) {
}
