package com.backend.university.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
@Table(name="faculty", schema="uni_database")

public class Faculty {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;

@NotNull
@NotEmpty
@Size(max=150)

private String name;


@Column(name="adress")
private String adress;

@Size(max=20)
@Column(name="phone_number")
private String phoneNumber;

@Size(max=100)
@Email
private String email;

@ManyToOne
@JoinColumn(name="university_id")
private University university;


@OneToMany(mappedBy = "faculty", cascade = {CascadeType.DETACH, CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
private Set<Department> departments;

public void addDepartment(Department department) {
     if(department == null)
         departments =new HashSet<>();
     departments.add(department);
}


//ünide fac set yapıldı, burda karşılaştırmak gerekir
@Override
    public boolean equals(Object obj) {

    if(obj == this)
        return true;

    if(obj == null || obj.getClass() != getClass())
        return false;

    Faculty faculty = (Faculty) obj;
    return faculty.getId().equals(this.id);
}

    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }
}
