package com.backend.university.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Objects;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="department", schema="uni-database")

public class Department {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @NotNull
     @NotEmpty
     @Size(max=150)
     private String name;


     @ManyToOne
     @JoinColumn(name="faculty_id")
     private Faculty faculty;

    @Override
    public boolean equals(Object obj) {
        if (obj == this) //kendimi kendimle kıyaslıyorum
            return true;

        if (obj == null || obj.getClass() != this.getClass())
            return false;

        Department department = (Department) obj;
        return department.getId().equals(this.id);

    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }
}
