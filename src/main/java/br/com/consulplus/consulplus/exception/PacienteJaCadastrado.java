package br.com.consulplus.consulplus.exception;

public class PacienteJaCadastrado extends RuntimeException {

    public PacienteJaCadastrado(String mensagem){
        super(mensagem);
    }
}
