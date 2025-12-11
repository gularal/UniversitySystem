package com.backend.university.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="role", schema="uni-database")
public class Role implements GrantedAuthority {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NotEmpty
    private String authority;

    @Override
    public boolean equals(Object obj) {
        if(obj == this)
            return true;
        if (obj == null || obj.getClass() != this.getClass())
        return false;

        Role role = (Role)  obj;

        return this.id.equals(role.getId());
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.id);
    }
}
