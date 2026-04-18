package com.AutoSeller.Project.Exception.GlobalException;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.Exception.SaveDataException;
import com.AutoSeller.Project.Exception.ValidationObjectException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //Maneja errores de Datos Ya Existentes (Conflict)
    @ExceptionHandler(DataExistException.class)
    public ResponseEntity<ErrorDetails> handleDataExistException(DataExistException ex, WebRequest request) {
        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false),
                HttpStatus.CONFLICT.value()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    //Maneja errores de No Encontrado (Not Found)
    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleDataNotFoundException(DataNotFoundException ex, WebRequest request) {
        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false),
                HttpStatus.NOT_FOUND.value()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    //Maneja errores al Guardar 
    @ExceptionHandler(SaveDataException.class)
    public ResponseEntity<ErrorDetails> handleSaveDataException(SaveDataException ex, WebRequest request) {
        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Maneja errores de Validación de Objetos
    @ExceptionHandler(ValidationObjectException.class)
    public ResponseEntity<ErrorDetails> handleValidationObjectException(ValidationObjectException ex, WebRequest request) {
        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Maneja errores de Credenciales Incorrectas
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorDetails> handleBadCredentialsException(BadCredentialsException ex, WebRequest request) {
        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false),
                HttpStatus.UNAUTHORIZED.value()
        );
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    //Maneja CUALQUIER otro error inesperado (El "catch-all")
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex, WebRequest request) {
        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                "An unexpected error occurred: " + ex.getMessage(),
                request.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
