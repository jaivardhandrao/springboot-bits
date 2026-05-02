package com.library.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Centralized exception handling for integrity violations and not-found cases.
 * Renders the shared error.jsp view.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, Model model) {
        model.addAttribute("errorTitle", "Resource Not Found");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleIntegrity(DataIntegrityViolationException ex, Model model) {
        Throwable rootCause = ex.getRootCause();
        String detail = rootCause != null ? rootCause.getMessage() : ex.getMessage();
        model.addAttribute("errorTitle", "Data Integrity Violation");
        model.addAttribute("errorMessage",
                "The operation violates a database constraint (e.g., duplicate ISBN, missing author, or null required field). Details: " + detail);
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneric(Exception ex, Model model) {
        model.addAttribute("errorTitle", "Unexpected Error");
        model.addAttribute("errorMessage", ex.getClass().getSimpleName() + ": " + ex.getMessage());
        return "error";
    }
}
