package com.backend.university.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;
@Getter
public class UserAlreadyRegisteredExceptions extends UniversityException {
    public UserAlreadyRegisteredExceptions(String message) {

        super(message, HttpStatus.CONFLICT);
    }
}
