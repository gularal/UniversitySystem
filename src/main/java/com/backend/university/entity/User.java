package com.backend.university.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
@Getter
@Setter
@Entity
@Table(name="user " ,schema = "uni-database")
public class User implements UserDetails { //interface'in implementasyonunu buluyor.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NotEmpty
    private String email;

    @NotNull
    @NotEmpty
    private String password;

    @ManyToMany(
            cascade={CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH},
            fetch = FetchType.EAGER
            )
    @JoinTable(
            name="user_role",
            schema = "uni-database",
            joinColumns = {@JoinColumn(name="user_id")},
            inverseJoinColumns={@JoinColumn(name="role_id")}
    )
    private Set<Role> roles;

    @Override
    public boolean equals(Object obj) {
      if(obj == this)
          return true;
      if (obj == null || obj.getClass() != this.getClass())
                return false;
      User user = (User) obj;

      return user.getId().equals(this.id);
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.id);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roles;
    }

    @Override
    public String getUsername() {
        return this.email; // username yada email ile giriş yap.biz email ile giriş yapdığımızı belirtiyoruz.
    }
}
