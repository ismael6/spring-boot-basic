package edu.school.test.restapijpa.errorhandler;

import edu.school.test.restapijpa.errorhandler.exception.StudentNameExistsException;
import edu.school.test.restapijpa.errorhandler.exception.StudentNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class StudentExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = {StudentNotFoundException.class})
    protected ResponseEntity<Object> handleNotFound(StudentNotFoundException ex, WebRequest request) {
        String bodyOfResponse = "Student not found with id " + ex.getStudentId();
        return handleExceptionInternal(ex, bodyOfResponse, new HttpHeaders(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(value = {StudentNameExistsException.class})
    protected ResponseEntity<Object> handleConflict(StudentNameExistsException ex, WebRequest request) {
        String bodyOfResponse = "Student already exists with name provided " + ex.getName();
        return handleExceptionInternal(ex, bodyOfResponse, new HttpHeaders(), HttpStatus.CONFLICT, request);
    }
}
