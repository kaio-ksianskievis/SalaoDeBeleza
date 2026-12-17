package com.ksianskievis.kaio.SalaoDeBeleza.handler;

import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoErro;
import com.ksianskievis.kaio.SalaoDeBeleza.exception.RegraDeNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<DtoErro>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fielderros = e.getFieldErrors();
        List<DtoErro> dtoErros = new ArrayList<>();
        fielderros.forEach(fielderro -> {

            String mensagem = messageSource.getMessage(fielderro, LocaleContextHolder.getLocale());
            DtoErro erro = new DtoErro(fielderro.getField(),mensagem);
            dtoErros.add(erro);
        });
        return ResponseEntity.badRequest().body(dtoErros);
    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<DtoErro> handleUsernameNotFoundException(UsernameNotFoundException e) {

        DtoErro erro = new DtoErro(e.getName(),e.getMessage());

        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<DtoErro> handleException(RegraDeNegocioException e) {
        DtoErro erro = new DtoErro(e.getLocalizedMessage(),e.getMessage());
        return ResponseEntity.badRequest().body(erro);
    }
}


