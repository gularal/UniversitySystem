package com.backend.university.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UniversityErrorResponse {
    private String message;
    private int status;
    private long timestamp;
    private LocalDateTime localDateTime;
}
// REST mimarisinde request geldiğinde hata olursa response döner

//UniversityException veya ondan türeyen herhangi bir hata olursa handle et.
//Bizim dışımızda yani UniversityException'dan türemeyen olursa handle et.