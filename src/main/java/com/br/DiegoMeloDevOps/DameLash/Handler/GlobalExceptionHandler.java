package com.br.DiegoMeloDevOps.DameLash.Handler;

import com.br.DiegoMeloDevOps.DameLash.Exception.BadRequestException;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// estamos dizendo ao framework que esta é a classe responsavel para tratar as exceções
@RestControllerAdvice
public class GlobalExceptionHandler {

    // aqui falamos qual exceção cada metodo ira tratar
    @ExceptionHandler(NotFoundException.class)
    // chamamos a entidade que representa uma resposta Http, e conseguimos controlar seus status e corpo da resposta
    public ResponseEntity<String> handleNotFound(NotFoundException ex){
        // retornamos o status e uma mensagem que sera atribuida no corpo qndo chamarmos o metodo que trata e exceção!
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    // para bad request
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<String> handleBadRequest(BadRequestException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }


}
