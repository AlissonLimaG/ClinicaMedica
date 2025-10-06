package br.com.clinicaMedica.demo.application;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(exception = MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(MethodArgumentNotValidException e) {
        Map<String, String> mensagem = new HashMap<>();

        var mensagemArray = Arrays.stream(e.getMessage().split(";")).toArray();
        var linha = mensagemArray[mensagemArray.length - 1];
        var mensagemFinal = linha.toString().replace("default message ", "")
                .replace("[", "")
                .replace("]", "")
                .trim();

        mensagem.put("mensagem", mensagemFinal);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensagem);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException e) {
        final Map<String, String> mensagem = new HashMap<>();
        mensagem.put("mensagem", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mensagem);
    }

}
