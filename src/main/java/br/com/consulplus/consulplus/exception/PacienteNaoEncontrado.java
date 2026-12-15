package br.com.consulplus.consulplus.exception;

public class PacienteNaoEncontrado extends RuntimeException {

    public PacienteNaoEncontrado(String mensagem){
        super(mensagem);
    }
}
