package com.backend.university.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

//her bir çağrının hata olursa arasına giren class.
@ControllerAdvice
public class UniversityGlobalExceptionHandler {



   @ExceptionHandler
   public ResponseEntity<UniversityErrorResponse> handleException(UniversityException exception) {
       UniversityErrorResponse universityErrorResponse = new UniversityErrorResponse(
               exception.getMessage(),
               exception.getHttpStatus().value(),
               System.currentTimeMillis(),
               LocalDateTime.now()
       );
       return new ResponseEntity<>(universityErrorResponse, exception.getHttpStatus());
   }
   @ExceptionHandler
    public ResponseEntity<UniversityErrorResponse> handleException(Exception exception) {
       //500 lü hatalar fırlatır.Tahmin edemediğim hatalar için...

       UniversityErrorResponse universityErrorResponse = new UniversityErrorResponse(
               exception.getMessage(),
               HttpStatus.INTERNAL_SERVER_ERROR.value(),
               System.currentTimeMillis(),
               LocalDateTime.now()
       );
       return new ResponseEntity<>(universityErrorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
   }


}
