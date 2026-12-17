package br.com.chamados.exception;

public class ChamadoNaoEncontradoException extends RuntimeException {
    public ChamadoNaoEncontradoException(String message) {
        super(message);
    }
}
