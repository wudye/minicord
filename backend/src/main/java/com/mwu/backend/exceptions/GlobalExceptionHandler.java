package com.mwu.backend.exceptions;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserControllerException.class)
    public String handleUserControllerException(UserControllerException ex) {
        // Handle the UserControllerException and return an appropriate error message
        return "Error: in user controller" + ex.getMessage();
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception ex) {
        // Handle other exceptions
        return "Error: in others cases  " + ex.getMessage();
    }
}
