package com.pwa.stock.exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Transforme les exceptions de TOUS les controleurs en reponses JSON homogenes :
 * { "status": 400, "message": "...", "date": "..." }
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    record ErreurApi(int status, String message, LocalDateTime date) { }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErreurApi> notFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErreurApi(404, ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(RegleMetierException.class)
    public ResponseEntity<ErreurApi> metier(RegleMetierException ex) {
        return ResponseEntity.badRequest()
                .body(new ErreurApi(400, ex.getMessage(), LocalDateTime.now()));
    }

    /** Erreurs de @Valid : on renvoie le premier champ invalide et son message. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErreurApi> validation(MethodArgumentNotValidException ex) {
        FieldError f = ex.getBindingResult().getFieldErrors().get(0);
        String msg = f.getField() + " : " + f.getDefaultMessage();
        return ResponseEntity.badRequest().body(new ErreurApi(400, msg, LocalDateTime.now()));
    }

    /** JSON illisible (ex. type de mouvement ou taille inconnue) -> 400 propre. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErreurApi> jsonIllisible(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(new ErreurApi(400, "Corps de requete invalide (JSON ou valeur d'enumeration incorrecte)",
                        LocalDateTime.now()));
    }
}
