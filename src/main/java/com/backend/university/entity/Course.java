package com.backend.university.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="course", schema="uni-database")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NotEmpty
    @Size(max=150)
    private String name;

    @Size(max=25)
private String code;

    private Double credit;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;



    @ManyToMany
    @JoinTable(
            name="course_instructor",
            schema = "uni-database",
            joinColumns = @JoinColumn(name="course_id"),
            inverseJoinColumns = @JoinColumn(name="instructor_id")

    )
    private Set<Instructor> instructors;
    public void addInstructor(Instructor instructor) {
        if(instructors == null)
            instructors = new HashSet<>();
        instructors.add(instructor);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;
        if(obj ==null || obj.getClass() != this.getClass())
            return false;

        Course course = (Course) obj;
        return course.getId().equals(this.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }

    public void add(Instructor instructor) {
    }
}
