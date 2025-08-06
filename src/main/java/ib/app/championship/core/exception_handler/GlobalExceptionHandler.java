package ib.app.championship.core.exception_handler;

import ib.app.championship.domain.exception.CampeonatoException;
import ib.app.championship.domain.exception.ObjetoNaoEncontradoException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(CampeonatoException.class)
    public ResponseEntity<Object> handleCampeonatoException(CampeonatoException exception, WebRequest request) {
        var path = ((ServletWebRequest) request).getRequest().getRequestURI();
        var status = HttpStatus.BAD_REQUEST;
        var error = new Error(path, exception.getMessage(), status.value(), LocalDateTime.now());

        return this.handleExceptionInternal(exception, error, new HttpHeaders(), status, request);
    }

    @ExceptionHandler(ObjetoNaoEncontradoException.class)
    public ResponseEntity<Object> handleObjetoNaoEncontradoException(ObjetoNaoEncontradoException exception, WebRequest request) {
        var path = ((ServletWebRequest) request).getRequest().getRequestURI();
        var status = HttpStatus.NOT_FOUND;
        var error = new Error(path, exception.getMessage(), status.value(), LocalDateTime.now());

        return this.handleExceptionInternal(exception, error, new HttpHeaders(), status, request);
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers, HttpStatusCode statusCode, WebRequest request) {
        ex.printStackTrace();
        return super.handleExceptionInternal(ex, body, headers, statusCode, request);
    }
}
