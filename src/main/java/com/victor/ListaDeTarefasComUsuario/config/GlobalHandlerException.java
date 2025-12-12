package com.victor.ListaDeTarefasComUsuario.config;

import com.victor.ListaDeTarefasComUsuario.exceptions.CredenciaisInvalidasException;
import com.victor.ListaDeTarefasComUsuario.exceptions.TarefaNaoEncontradaException;
import com.victor.ListaDeTarefasComUsuario.exceptions.UsuarioNaoEncontradoException;
import com.victor.ListaDeTarefasComUsuario.exceptions.UsuarioNomeDeAcessoDuplicadoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handlerValidationErrors(MethodArgumentNotValidException ex){
        Map<String, String> errosControlados = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(
                error -> errosControlados.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errosControlados);
    }

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<?> handlerUsuarioNaoEncontradoException(UsuarioNaoEncontradoException ex){
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(UsuarioNomeDeAcessoDuplicadoException.class)
    public ResponseEntity<?> handlerUsuarioNomeDeAcessoDuplicadoException(UsuarioNomeDeAcessoDuplicadoException ex){
        return ResponseEntity.status(409).body(ex.getMessage());

    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
    public ResponseEntity<?> handlerCredenciaisInvalidasException(CredenciaisInvalidasException ex){
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    // Corrigi os erros dessa exceção
    @ExceptionHandler(TarefaNaoEncontradaException.class)
    public ResponseEntity<?> handlerTarefaNaoEncontradaException(TarefaNaoEncontradaException ex){
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
