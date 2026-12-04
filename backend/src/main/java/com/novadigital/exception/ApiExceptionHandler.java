package com.novadigital.exception;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {
 @Override protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,HttpHeaders headers,HttpStatusCode status,WebRequest request){Map<String,String> fields=new LinkedHashMap<>();ex.getBindingResult().getFieldErrors().forEach(e->fields.putIfAbsent(e.getField(),e.getDefaultMessage()));ProblemDetail p=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"One or more fields are invalid");p.setTitle("Validation failed");p.setProperty("fields",fields);return ResponseEntity.badRequest().body(p);}
 @ExceptionHandler(NoSuchElementException.class) ResponseEntity<ProblemDetail> notFound(NoSuchElementException ex){ProblemDetail p=ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,ex.getMessage());return ResponseEntity.status(404).body(p);}
 @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<ProblemDetail> badRequest(IllegalArgumentException ex){ProblemDetail p=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,ex.getMessage());return ResponseEntity.badRequest().body(p);}
 @ExceptionHandler(Exception.class) ResponseEntity<ProblemDetail> unexpected(Exception ex){ProblemDetail p=ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,"An unexpected error occurred");return ResponseEntity.internalServerError().body(p);}
}
