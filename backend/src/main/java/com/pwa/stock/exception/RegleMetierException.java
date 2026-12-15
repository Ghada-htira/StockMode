package com.pwa.stock.exception;

/** Levee quand une regle metier est violee (stock insuffisant...) -> HTTP 400. */
public class RegleMetierException extends RuntimeException {
    public RegleMetierException(String message) { super(message); }
}
