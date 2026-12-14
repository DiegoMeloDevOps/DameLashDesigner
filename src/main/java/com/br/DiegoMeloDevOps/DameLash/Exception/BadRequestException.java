package com.br.DiegoMeloDevOps.DameLash.Exception;

public class BadRequestException extends RuntimeException {

    public BadRequestException (String mensagem){
        super(mensagem);
    }

}
